package com.example.magazinbuvi.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.magazinbuvi.domain.model.Order
import com.example.magazinbuvi.domain.model.Product
import com.example.magazinbuvi.ui.components.ProductIllustration
import com.example.magazinbuvi.ui.state.AdminUiState
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminScreen(
    state: AdminUiState,
    message: String?,
    onMessageShown: () -> Unit,
    onSaveProduct: (Product) -> Unit,
    onDeleteProduct: (Int) -> Unit,
    onUpdateOrderStatus: (Int, String) -> Unit,
    onToggleUserAdmin: (Int, Boolean) -> Unit,
    onCreateAdmin: (String, String, String, String, String) -> Unit,
    currentUserId: Int?
) {
    var showDialog by remember { mutableStateOf(false) }
    var editingProduct by remember { mutableStateOf<Product?>(null) }
    var showAdminForm by remember { mutableStateOf(false) }
    var adminName by remember { mutableStateOf("") }
    var adminEmail by remember { mutableStateOf("") }
    var adminPhone by remember { mutableStateOf("") }
    var adminPassword by remember { mutableStateOf("") }
    var adminAddress by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Админ-панель",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
            )
            Button(onClick = {
                editingProduct = null
                showDialog = true
            }) {
                Text("Добавить товар")
            }
        }

        if (!message.isNullOrBlank()) {
            LaunchedEffect(message) {
                delay(2400)
                onMessageShown()
            }
            Text(
                text = message,
                color = if (message.contains("ошиб", ignoreCase = true)) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
            )
        }

        Text("Каталог", style = MaterialTheme.typography.titleLarge)
        if (state.products.isEmpty()) {
            Surface(tonalElevation = 2.dp, shape = RoundedCornerShape(24.dp)) {
                Text(
                    text = "Каталог пуст",
                    modifier = Modifier.padding(24.dp)
                )
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(state.products) { product ->
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            ProductIllustration(
                                imageName = product.imageUrl,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                            )
                            Text(product.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                            Text("Бренд: ${product.brand}")
                            Text("Цена: ${product.price.toInt()} ₽")
                            Text("Категория: ${product.category}")
                            Text("Подкатегория: ${product.subCategory}")
                            if (product.sizes.isNotEmpty()) {
                                Text("Размеры: ${product.sizes.joinToString(", ")}")
                            }
                            Text("Избранный: ${if (product.isFeatured) "Да" else "Нет"}")
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                TextButton(onClick = {
                                    editingProduct = product
                                    showDialog = true
                                }) {
                                    Text("Редактировать")
                                }
                                TextButton(onClick = { onDeleteProduct(product.id) }) {
                                    Text("Удалить")
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text("Заказы", style = MaterialTheme.typography.titleLarge)
        if (state.orders.isEmpty()) {
            Text("Заказов пока нет", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                items(state.orders) { order ->
                    AdminOrderCard(order = order, onUpdateStatus = onUpdateOrderStatus)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text("Пользователи", style = MaterialTheme.typography.titleLarge)
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Добавление администратора", style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "Создайте учётную запись с правами админа прямо из панели",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                    }
                    TextButton(onClick = { showAdminForm = !showAdminForm }) {
                        Text(if (showAdminForm) "Свернуть" else "Открыть форму")
                    }
                }
                if (showAdminForm) {
                    val isAdminFormValid = adminName.isNotBlank() &&
                        adminEmail.contains('@') &&
                        adminPassword.length >= 6
                    OutlinedTextField(
                        value = adminName,
                        onValueChange = { adminName = it },
                        label = { Text("Имя") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = adminEmail,
                        onValueChange = { adminEmail = it },
                        label = { Text("Email") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                    )
                    OutlinedTextField(
                        value = adminPhone,
                        onValueChange = { adminPhone = it },
                        label = { Text("Телефон") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                    )
                    OutlinedTextField(
                        value = adminPassword,
                        onValueChange = { adminPassword = it },
                        label = { Text("Пароль (мин. 6 символов)") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        visualTransformation = PasswordVisualTransformation()
                    )
                    OutlinedTextField(
                        value = adminAddress,
                        onValueChange = { adminAddress = it },
                        label = { Text("Адрес") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Пароль шифруется перед сохранением",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                        Button(
                            onClick = {
                                onCreateAdmin(
                                    adminName.trim(),
                                    adminEmail.trim(),
                                    adminPhone.trim(),
                                    adminPassword,
                                    adminAddress.trim()
                                )
                                adminName = ""
                                adminEmail = ""
                                adminPhone = ""
                                adminPassword = ""
                                adminAddress = ""
                                showAdminForm = false
                            },
                            enabled = isAdminFormValid
                        ) {
                            Text("Сохранить")
                        }
                    }
                }
            }
        }
        if (state.users.isEmpty()) {
            Text("Пользователей пока нет", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                state.users.forEach { user ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(user.name, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold))
                                Text(user.email, style = MaterialTheme.typography.bodySmall)
                                Text(user.phone, style = MaterialTheme.typography.bodySmall)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("Администратор", style = MaterialTheme.typography.labelLarge)
                                Switch(
                                    checked = user.isAdmin,
                                    onCheckedChange = {
                                        onToggleUserAdmin(user.id, it)
                                    },
                                    enabled = user.id != currentUserId
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showDialog) {
        AdminProductDialog(
            product = editingProduct,
            onDismiss = {
                showDialog = false
                editingProduct = null
            },
            onSave = {
                onSaveProduct(it)
                showDialog = false
                editingProduct = null
            }
        )
    }
}

@Composable
private fun AdminOrderCard(order: Order, onUpdateStatus: (Int, String) -> Unit) {
    val statuses = listOf("Новый", "В обработке", "В доставке", "Доставлен")
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Заказ #${order.id}", fontWeight = FontWeight.Bold)
            Text("Итого: ${order.totalPrice.toInt()} ₽")
            Text("Оплата: ${order.paymentMethod}")
            Text("Адрес: ${order.address}")
            if (order.items.isNotEmpty()) {
                Divider()
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    order.items.forEach { item ->
                        Text(
                            text = "${item.product.brand} ${item.product.name}",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                        Text(
                            text = "Размер ${item.size}, ${item.quantity} шт. — ${(item.price * item.quantity).toInt()} ₽",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                statuses.forEach { status ->
                    FilterChip(
                        selected = order.status == status,
                        onClick = { onUpdateStatus(order.id, status) },
                        label = { Text(status) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AdminProductDialog(
    product: Product?,
    onDismiss: () -> Unit,
    onSave: (Product) -> Unit
) {
    var name by remember(product) { mutableStateOf(product?.name.orEmpty()) }
    var brand by remember(product) { mutableStateOf(product?.brand.orEmpty()) }
    var category by remember(product) { mutableStateOf(product?.category.orEmpty()) }
    var subCategory by remember(product) { mutableStateOf(product?.subCategory.orEmpty()) }
    var color by remember(product) { mutableStateOf(product?.color.orEmpty()) }
    var price by remember(product) { mutableStateOf(if (product != null) product.price.toString() else "") }
    var sizes by remember(product) { mutableStateOf(product?.sizes?.joinToString(", ") ?: "36, 37, 38") }
    var description by remember(product) { mutableStateOf(product?.description.orEmpty()) }
    var imageName by remember(product) { mutableStateOf(product?.imageUrl ?: "shoe_placeholder") }
    var isFeatured by remember(product) { mutableStateOf(product?.isFeatured ?: false) }
    val scrollState = rememberScrollState()

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            Button(
                onClick = {
                    val priceValue = price.toDoubleOrNull() ?: 0.0
                    val sizeList = sizes.split(',').mapNotNull { it.trim().toIntOrNull() }
                    if (name.isNotBlank() && brand.isNotBlank() && priceValue > 0 && sizeList.isNotEmpty()) {
                        onSave(
                            Product(
                                id = product?.id ?: 0,
                                name = name,
                                brand = brand,
                                price = priceValue,
                                description = description.ifBlank { "" },
                                color = color.ifBlank { "" },
                                category = category.ifBlank { "Обувь" },
                                subCategory = subCategory.ifBlank { "Кроссовки" },
                                imageUrl = imageName.ifBlank { "shoe_placeholder" },
                                sizes = sizeList,
                                isFeatured = isFeatured
                            )
                        )
                    }
                },
                enabled = name.isNotBlank() && brand.isNotBlank() && price.toDoubleOrNull() != null
            ) {
                Text("Сохранить")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Отмена") }
        },
        title = { Text(if (product == null) "Новый товар" else "Редактирование товара") },
        text = {
            Column(
                modifier = Modifier
                    .heightIn(max = 520.dp)
                    .verticalScroll(scrollState),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ProductIllustration(
                    imageName = imageName,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .clip(RoundedCornerShape(16.dp))
                )
                Text(
                    text = "URL или имя ресурса изображения",
                    style = MaterialTheme.typography.bodySmall
                )
                val presets = listOf(
                    "https://respect-shoes.ru/upload/resize_cache/iblock/185/300_300_0/9lxeicva93vdcd7zwk7osawxu0277wzw.JPG",
                    "https://respect-shoes.ru/upload/resize_cache/iblock/26a/300_300_0/15mstcz5bny5kex0r2iozi47qjcbudlq.JPG",
                    "https://respect-shoes.ru/upload/resize_cache/iblock/f3a/300_300_0/pihymcfdd07p6fwlm3qqa2l2csesciza.JPG",
                    "https://respect-shoes.ru/upload/resize_cache/iblock/049/300_300_0/vd8dhbl23kyxbhx2ih940i8fmoubrmtw.JPG",
                    "https://respect-shoes.ru/upload/resize_cache/iblock/1e4/300_300_0/td9bd2txynaqtfjgud7bg0m8uxykvneu.JPG",
                    "https://respect-shoes.ru/upload/resize_cache/iblock/2b9/300_300_0/9kqyovplbyxgyf31yer8418noygaq99u.JPG",
                    "shoe_placeholder"
                )
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    presets.forEachIndexed { index, preset ->
                        val label = if (preset.startsWith("http")) {
                            "Фото ${index + 1}"
                        } else {
                            preset.removePrefix("shoe_").replace('_', ' ')
                        }
                        FilterChip(
                            selected = imageName == preset,
                            onClick = { imageName = preset },
                            label = { Text(label) }
                        )
                    }
                }
                OutlinedTextField(value = imageName, onValueChange = { imageName = it }, label = { Text("Имя ресурса") })
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Название") })
                OutlinedTextField(value = brand, onValueChange = { brand = it }, label = { Text("Бренд") })
                OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("Категория") })
                OutlinedTextField(value = subCategory, onValueChange = { subCategory = it }, label = { Text("Подкатегория") })
                OutlinedTextField(value = color, onValueChange = { color = it }, label = { Text("Цвет") })
                OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Цена") })
                OutlinedTextField(value = sizes, onValueChange = { sizes = it }, label = { Text("Размеры через запятую") })
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Описание") },
                    maxLines = 4
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Пометить как избранное")
                    Switch(checked = isFeatured, onCheckedChange = { isFeatured = it })
                }
            }
        }
    )
}
