package com.example.magazinbuvi.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.magazinbuvi.data.repository.AppRepository
import com.example.magazinbuvi.domain.model.CartItem
import com.example.magazinbuvi.domain.model.CartItemDetail
import com.example.magazinbuvi.domain.model.Order
import com.example.magazinbuvi.domain.model.Product
import com.example.magazinbuvi.domain.model.ProductFilter
import com.example.magazinbuvi.domain.model.User
import com.example.magazinbuvi.domain.model.HomeBanner
import com.example.magazinbuvi.ui.state.AdminUiState
import com.example.magazinbuvi.ui.state.CartUiState
import com.example.magazinbuvi.ui.state.CatalogUiState
import com.example.magazinbuvi.ui.state.OrdersUiState
import com.example.magazinbuvi.ui.state.ProfileUiState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AppViewModel(private val repository: AppRepository) : ViewModel() {
    private data class CatalogInput(
        val products: List<Product>,
        val filter: ProductFilter,
        val brands: List<String>,
        val categories: List<String>,
        val subCategories: List<String>,
        val banners: List<HomeBanner>
    )
    private val filterState = MutableStateFlow(ProductFilter())
    private val messageState = MutableStateFlow<String?>(null)
    private val brandsState = MutableStateFlow<List<String>>(emptyList())
    private val categoriesState = MutableStateFlow<List<String>>(emptyList())
    private val subCategoriesState = MutableStateFlow<List<String>>(emptyList())
    private val bannersState: StateFlow<List<HomeBanner>> = repository.homeBanners.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )
    private val adminUsers: StateFlow<List<User>> = repository.usersFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    val message: StateFlow<String?> = messageState

    val currentUser: StateFlow<User?> = repository.activeUserFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = null
    )

    private val products: StateFlow<List<Product>> = repository.productsFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    private val catalogInput: Flow<CatalogInput> = combine(products, filterState) { products, filter ->
        CatalogInput(
            products = products,
            filter = filter,
            brands = emptyList(),
            categories = emptyList(),
            subCategories = emptyList(),
            banners = emptyList()
        )
    }
        .combine(brandsState) { input, brands ->
            input.copy(brands = brands)
        }
        .combine(categoriesState) { input, categories ->
            input.copy(categories = categories)
        }
        .combine(subCategoriesState) { input, subCategories ->
            input.copy(subCategories = subCategories)
        }
        .combine(bannersState) { input, banners ->
            input.copy(banners = banners)
        }

    val catalogState: StateFlow<CatalogUiState> = catalogInput
        .map { input ->
            val products = input.products
            val filter = input.filter
            val filtered = applyFilter(products, filter)
            val effectiveBrands = if (input.brands.isNotEmpty()) input.brands else products.map { it.brand }.distinct().sorted()
            val effectiveCategories = if (input.categories.isNotEmpty()) input.categories else products.map { it.category }.distinct().sorted()
            val effectiveSubCategories = when {
                filter.category != null ->
                    products.filter { it.category.equals(filter.category, ignoreCase = true) }
                        .map { it.subCategory }
                        .distinct()
                        .sorted()
                input.subCategories.isNotEmpty() -> input.subCategories
                else -> products.map { it.subCategory }.distinct().sorted()
            }
            CatalogUiState(
                products = filtered,
                featured = products.filter { it.isFeatured },
                filter = filter,
                brands = effectiveBrands,
                categories = effectiveCategories,
                subCategories = effectiveSubCategories,
                banners = input.banners
            )
        }
        .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = CatalogUiState()
    )

    private val cartItems: StateFlow<List<CartItemDetail>> = currentUser
        .flatMapLatest { user ->
            if (user == null) {
                flowOf(emptyList())
            } else {
                repository.observeCartDetails(user.id)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    val cartState: StateFlow<CartUiState> = cartItems
        .map { CartUiState(it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = CartUiState()
        )

    val profileState: StateFlow<ProfileUiState> = currentUser
        .map { ProfileUiState(it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ProfileUiState()
        )

    private val userOrders: StateFlow<List<Order>> = currentUser
        .flatMapLatest { user ->
            if (user == null) flowOf(emptyList()) else repository.observeOrders(user.id)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    val ordersState: StateFlow<OrdersUiState> = userOrders
        .map { OrdersUiState(it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = OrdersUiState()
        )

    private val adminOrders = repository.observeAllOrders().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    val adminState: StateFlow<AdminUiState> = combine(
        currentUser,
        products,
        adminOrders,
        adminUsers
    ) { user, productsList, orders, users ->
        if (user?.isAdmin == true) {
            AdminUiState(products = productsList, orders = orders, users = users)
        } else {
            AdminUiState()
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AdminUiState()
    )

    init {
        viewModelScope.launch {
            brandsState.value = repository.getAvailableBrands()
            categoriesState.value = repository.getAvailableCategories()
            subCategoriesState.value = repository.getAvailableSubCategories()
        }
    }

    fun refreshFilters() {
        viewModelScope.launch {
            brandsState.value = repository.getAvailableBrands()
            categoriesState.value = repository.getAvailableCategories()
            subCategoriesState.value = repository.getAvailableSubCategories()
        }
    }

    fun updateFilter(update: (ProductFilter) -> ProductFilter) {
        filterState.value = update(filterState.value)
    }

    fun resetFilter() {
        filterState.value = ProductFilter()
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val result = repository.login(email, password)
            messageState.value = result.exceptionOrNull()?.message ?: "С возвращением!"
        }
    }

    fun register(
        name: String,
        email: String,
        phone: String,
        password: String,
        address: String
    ) {
        viewModelScope.launch {
            val result = repository.registerUser(name, email, phone, password, address)
            messageState.value = result.exceptionOrNull()?.message ?: "Аккаунт создан"
        }
    }

    fun logout() {
        viewModelScope.launch {
            repository.logout()
        }
    }

    fun updateProfile(name: String, phone: String, address: String) {
        val user = currentUser.value ?: return
        viewModelScope.launch {
            repository.updateProfile(user.id, name, phone, address)
            messageState.value = "Профиль обновлён"
        }
    }

    fun addToCart(productId: Int, size: Int, quantity: Int) {
        val user = currentUser.value
        if (user == null) {
            messageState.value = "Авторизуйтесь, чтобы добавить товар"
            return
        }
        viewModelScope.launch {
            repository.addToCart(user.id, productId, size, quantity)
            messageState.value = "Товар добавлен в корзину"
        }
    }

    fun updateCartItem(productId: Int, size: Int, quantity: Int) {
        val user = currentUser.value ?: return
        viewModelScope.launch {
            repository.updateCartItem(user.id, CartItem(productId, size, quantity))
        }
    }

    fun removeCartItem(productId: Int, size: Int) {
        val user = currentUser.value ?: return
        viewModelScope.launch {
            repository.removeFromCart(user.id, productId, size)
        }
    }

    fun placeOrder(address: String, paymentMethod: String) {
        val user = currentUser.value
        if (user == null) {
            messageState.value = "Авторизуйтесь, чтобы оформить заказ"
            return
        }
        val items = cartItems.value
        viewModelScope.launch {
            val result = repository.placeOrder(user.id, items, address, paymentMethod)
            messageState.value = result.fold(
                onSuccess = { orderId -> "Заказ №${orderId} оформлен" },
                onFailure = { it.message ?: "Не удалось оформить заказ" }
            )
        }
    }

    fun updateOrderStatus(orderId: Int, status: String) {
        viewModelScope.launch {
            repository.updateOrderStatus(orderId, status)
            messageState.value = "Статус заказа обновлён"
        }
    }

    fun saveProduct(product: Product) {
        viewModelScope.launch {
            repository.saveProduct(product)
            messageState.value = "Каталог обновлён"
            refreshFilters()
        }
    }

    fun deleteProduct(productId: Int) {
        viewModelScope.launch {
            repository.deleteProduct(productId)
            messageState.value = "Товар удалён"
            refreshFilters()
        }
    }

    fun createAdmin(name: String, email: String, phone: String, password: String, address: String) {
        viewModelScope.launch {
            val result = repository.createAdminAccount(name, email, phone, password, address)
            messageState.value = result.fold(
                onSuccess = { "Администратор добавлен" },
                onFailure = { it.message ?: "Не удалось создать администратора" }
            )
        }
    }

    fun updateUserAdmin(userId: Int, isAdmin: Boolean) {
        viewModelScope.launch {
            repository.setUserAdmin(userId, isAdmin)
            messageState.value = "Роль обновлена"
        }
    }

    fun clearMessage() {
        messageState.value = null
    }

    fun findProduct(productId: Int): Product? = products.value.firstOrNull { it.id == productId }

    private fun applyFilter(products: List<Product>, filter: ProductFilter): List<Product> {
        return products.filter { product ->
            val queryMatch = filter.query.isBlank() || product.name.contains(filter.query, ignoreCase = true) ||
                product.brand.contains(filter.query, ignoreCase = true)
            val brandMatch = filter.brand == null || product.brand.equals(filter.brand, ignoreCase = true)
            val categoryMatch = filter.category == null || product.category.equals(filter.category, ignoreCase = true)
            val subCategoryMatch = filter.subCategory == null || product.subCategory.equals(filter.subCategory, ignoreCase = true)
            val sizeMatch = filter.size == null || product.sizes.contains(filter.size)
            val minPriceMatch = filter.minPrice == null || product.price >= filter.minPrice
            val maxPriceMatch = filter.maxPrice == null || product.price <= filter.maxPrice
            val featuredMatch = !filter.onlyFeatured || product.isFeatured
            queryMatch && brandMatch && categoryMatch && subCategoryMatch && sizeMatch && minPriceMatch && maxPriceMatch && featuredMatch
        }
    }
}
