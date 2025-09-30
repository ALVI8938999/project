package com.example.magazinbuvi.data.repository

import com.example.magazinbuvi.data.HashUtils
import com.example.magazinbuvi.data.local.dao.CartDao
import com.example.magazinbuvi.data.local.dao.OrderDao
import com.example.magazinbuvi.data.local.dao.ProductDao
import com.example.magazinbuvi.data.local.dao.UserDao
import com.example.magazinbuvi.data.local.db.MagazinbuviDatabase
import com.example.magazinbuvi.data.local.db.SampleData
import com.example.magazinbuvi.data.local.entity.CartItemEntity
import com.example.magazinbuvi.data.local.entity.OrderEntity
import com.example.magazinbuvi.data.local.entity.OrderItemEntity
import com.example.magazinbuvi.data.local.entity.ProductEntity
import com.example.magazinbuvi.data.local.entity.UserEntity
import com.example.magazinbuvi.data.local.preferences.SessionPreferences
import com.example.magazinbuvi.domain.model.CartItem
import com.example.magazinbuvi.domain.model.CartItemDetail
import com.example.magazinbuvi.domain.model.Order
import com.example.magazinbuvi.domain.model.OrderItem
import com.example.magazinbuvi.domain.model.HomeBanner
import com.example.magazinbuvi.domain.model.Product
import com.example.magazinbuvi.domain.model.ProductFilter
import com.example.magazinbuvi.domain.model.User
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import java.util.Date

class AppRepository(
    database: MagazinbuviDatabase,
    private val sessionPreferences: SessionPreferences,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) {
    private val userDao: UserDao = database.userDao()
    private val productDao: ProductDao = database.productDao()
    private val cartDao: CartDao = database.cartDao()
    private val orderDao: OrderDao = database.orderDao()

    val productsFlow: Flow<List<Product>> = productDao.observeAll().map { entities ->
        entities.map { it.toDomain() }
    }

    val homeBanners: Flow<List<HomeBanner>> = flowOf(SampleData.banners())

    val usersFlow: Flow<List<User>> = userDao.observeAllUsers().map { entities ->
        entities.map { it.toDomain() }
    }

    val activeUserFlow: Flow<User?> = sessionPreferences.activeUserId
        .flatMapLatest { userId ->
            if (userId == null) {
                flowOf(null)
            } else {
                userDao.observeUserById(userId).map { entity -> entity?.toDomain() }
            }
        }
        .onStart { ensureSeeded() }

    fun observeCartDetails(userId: Int): Flow<List<CartItemDetail>> =
        combine(cartDao.observeCart(userId), productsFlow) { items, products ->
            val productMap = products.associateBy { it.id }
            items.mapNotNull { item ->
                val product = productMap[item.productId] ?: return@mapNotNull null
                CartItemDetail(
                    product = product,
                    size = item.size,
                    quantity = item.quantity,
                    price = product.price
                )
            }
        }

    fun observeOrders(userId: Int): Flow<List<Order>> =
        combine(orderDao.observeOrders(userId), productsFlow) { ordersWithItems, products ->
            val productMap = products.associateBy { it.id }
            ordersWithItems.map { entry ->
                entry.toDomain(productMap)
            }
        }

    fun observeAllOrders(): Flow<List<Order>> =
        combine(orderDao.observeAllOrders(), productsFlow) { ordersWithItems, products ->
            val productMap = products.associateBy { it.id }
            ordersWithItems.map { entry ->
                entry.toDomain(productMap)
            }
        }

    suspend fun getAvailableBrands(): List<String> = withContext(ioDispatcher) {
        productDao.getBrands().map { it.trim() }
    }

    suspend fun getAvailableCategories(): List<String> = withContext(ioDispatcher) {
        productDao.getCategories().map { it.trim() }
    }

    suspend fun getAvailableSubCategories(): List<String> = withContext(ioDispatcher) {
        productDao.getSubCategories().map { it.trim() }
    }

    suspend fun login(email: String, password: String): Result<User> = withContext(ioDispatcher) {
        val user = userDao.getUserByEmail(email.trim())
            ?: return@withContext Result.failure(IllegalStateException("Пользователь не найден"))
        val hashed = HashUtils.hash(password)
        return@withContext if (hashed == user.passwordHash) {
            sessionPreferences.setActiveUserId(user.id)
            Result.success(user.toDomain())
        } else {
            Result.failure(IllegalArgumentException("Неверный пароль"))
        }
    }

    suspend fun registerUser(
        name: String,
        email: String,
        phone: String,
        password: String,
        address: String,
        isAdmin: Boolean = false
    ): Result<User> = withContext(ioDispatcher) {
        val sanitizedEmail = email.trim().lowercase()
        val existing = userDao.getUserByEmail(sanitizedEmail)
        if (existing != null) {
            return@withContext Result.failure(IllegalStateException("Такой email уже зарегистрирован"))
        }
        val userEntity = UserEntity(
            name = name.trim(),
            email = sanitizedEmail,
            phone = phone.trim(),
            passwordHash = HashUtils.hash(password),
            address = address.trim(),
            isAdmin = isAdmin
        )
        val id = userDao.insert(userEntity).toInt()
        val created = userDao.getUserById(id)
            ?: return@withContext Result.failure(IllegalStateException("Ошибка регистрации"))
        sessionPreferences.setActiveUserId(created.id)
        Result.success(created.toDomain())
    }

    suspend fun createAdminAccount(
        name: String,
        email: String,
        phone: String,
        password: String,
        address: String
    ): Result<Unit> = withContext(ioDispatcher) {
        val sanitizedEmail = email.trim().lowercase()
        val existing = userDao.getUserByEmail(sanitizedEmail)
        if (existing != null) {
            return@withContext Result.failure(IllegalStateException("Такой email уже зарегистрирован"))
        }
        val adminEntity = UserEntity(
            name = name.trim(),
            email = sanitizedEmail,
            phone = phone.trim(),
            passwordHash = HashUtils.hash(password),
            address = address.trim().ifBlank { "" },
            isAdmin = true
        )
        userDao.insert(adminEntity)
        Result.success(Unit)
    }

    suspend fun logout() {
        sessionPreferences.setActiveUserId(null)
    }

    suspend fun updateProfile(userId: Int, name: String, phone: String, address: String) = withContext(ioDispatcher) {
        val entity = userDao.getUserById(userId) ?: return@withContext
        val updated = entity.copy(
            name = name.trim(),
            phone = phone.trim(),
            address = address.trim()
        )
        userDao.update(updated)
    }

    suspend fun addToCart(userId: Int, productId: Int, size: Int, quantity: Int) = withContext(ioDispatcher) {
        val existing = cartDao.observeCart(userId).first().firstOrNull {
            it.productId == productId && it.size == size
        }
        val newQuantity = (existing?.quantity ?: 0) + quantity
        cartDao.upsert(
            CartItemEntity(
                userId = userId,
                productId = productId,
                size = size,
                quantity = newQuantity
            )
        )
    }

    suspend fun updateCartItem(userId: Int, item: CartItem) = withContext(ioDispatcher) {
        if (item.quantity <= 0) {
            cartDao.deleteItem(userId, item.productId, item.size)
        } else {
            cartDao.upsert(
                CartItemEntity(
                    userId = userId,
                    productId = item.productId,
                    size = item.size,
                    quantity = item.quantity
                )
            )
        }
    }

    suspend fun removeFromCart(userId: Int, productId: Int, size: Int) = withContext(ioDispatcher) {
        cartDao.deleteItem(userId, productId, size)
    }

    suspend fun clearCart(userId: Int) = withContext(ioDispatcher) {
        cartDao.clearCart(userId)
    }

    suspend fun placeOrder(
        userId: Int,
        items: List<CartItemDetail>,
        address: String,
        paymentMethod: String
    ): Result<Int> = withContext(ioDispatcher) {
        if (items.isEmpty()) {
            return@withContext Result.failure(IllegalStateException("Корзина пуста"))
        }
        val totalPrice = items.sumOf { it.total }
        val order = OrderEntity(
            userId = userId,
            totalPrice = totalPrice,
            address = address,
            status = "Новый",
            paymentMethod = paymentMethod,
            createdAt = Date().time
        )
        val orderId = orderDao.insertOrder(order).toInt()
        val orderItems = items.map {
            OrderItemEntity(
                orderId = orderId,
                productId = it.product.id,
                size = it.size,
                quantity = it.quantity,
                price = it.price
            )
        }
        orderDao.insertItems(orderItems)
        cartDao.clearCart(userId)
        Result.success(orderId)
    }

    suspend fun updateOrderStatus(orderId: Int, status: String) = withContext(ioDispatcher) {
        orderDao.updateStatus(orderId, status)
    }

    private suspend fun ensureSeeded() = withContext(ioDispatcher) {
        val hasUsers = userDao.count() > 0
        val hasProducts = productDao.count() > 0
        if (!hasUsers) {
            userDao.insertAll(SampleData.defaultUsers())
        }
        if (!hasProducts) {
            productDao.insertAll(SampleData.products())
        }
    }

    suspend fun findProductById(id: Int): Product? = withContext(ioDispatcher) {
        productDao.getById(id)?.toDomain()
    }

    suspend fun saveProduct(product: Product) = withContext(ioDispatcher) {
        val entity = ProductEntity(
            id = product.id,
            name = product.name,
            brand = product.brand,
            price = product.price,
            description = product.description,
            color = product.color,
            category = product.category.trim(),
            subCategory = product.subCategory.trim(),
            imageUrl = product.imageUrl,
            sizes = product.sizes,
            isFeatured = product.isFeatured
        )
        if (entity.id == 0) {
            productDao.insert(entity)
        } else {
            productDao.update(entity)
        }
    }

    suspend fun deleteProduct(id: Int) = withContext(ioDispatcher) {
        val entity = productDao.getById(id) ?: return@withContext
        productDao.delete(entity)
    }

    suspend fun setUserAdmin(userId: Int, isAdmin: Boolean) = withContext(ioDispatcher) {
        val user = userDao.getUserById(userId) ?: return@withContext
        userDao.update(user.copy(isAdmin = isAdmin))
    }

    private fun ProductEntity.toDomain(): Product = Product(
        id = id,
        name = name,
        brand = brand,
        price = price,
        description = description,
        color = color,
        category = category,
        subCategory = subCategory,
        imageUrl = imageUrl,
        sizes = sizes,
        isFeatured = isFeatured
    )

    private fun UserEntity.toDomain(): User = User(
        id = id,
        name = name,
        email = email,
        phone = phone,
        address = address,
        isAdmin = isAdmin
    )

    private fun com.example.magazinbuvi.data.local.entity.OrderWithItems.toDomain(
        productMap: Map<Int, Product>
    ): Order = Order(
        id = order.id,
        userId = order.userId,
        totalPrice = order.totalPrice,
        address = order.address,
        status = order.status,
        paymentMethod = order.paymentMethod,
        createdAt = order.createdAt,
        items = items.mapNotNull { item ->
            val product = productMap[item.productId] ?: return@mapNotNull null
            OrderItem(
                product = product,
                size = item.size,
                quantity = item.quantity,
                price = item.price
            )
        }
    )
}
