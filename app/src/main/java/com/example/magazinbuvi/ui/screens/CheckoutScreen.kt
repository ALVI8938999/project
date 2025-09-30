package com.example.magazinbuvi.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.magazinbuvi.ui.state.CartUiState
import kotlinx.coroutines.delay
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import com.example.magazinbuvi.ui.components.ProductIllustration
import androidx.compose.material3.Divider

@Composable
fun CheckoutScreen(
    cartState: CartUiState,
    defaultAddress: String,
    onConfirm: (String, String) -> Unit,
    message: String?,
    onMessageShown: () -> Unit,
    onOrderSuccess: () -> Unit
) {
    var address by remember(defaultAddress) { mutableStateOf(defaultAddress) }
    var selectedPayment by remember { mutableStateOf("СБП") }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = "Оформление заказа",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
        )

        Card(shape = CardDefaults.outlinedShape) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Адрес доставки", style = MaterialTheme.typography.titleMedium)
                OutlinedTextField(
                    value = address,
                    onValueChange = { address = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = false,
                    maxLines = 3
                )
            }
        }

        Card(shape = CardDefaults.outlinedShape) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Оплата", style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    listOf("СБП", "При получении", "Картой курьеру").forEach { method ->
                        FilterChip(
                            selected = selectedPayment == method,
                            onClick = { selectedPayment = method },
                            label = { Text(method) }
                        )
                    }
                }
            }
        }

        Card(shape = CardDefaults.outlinedShape) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Состав заказа", style = MaterialTheme.typography.titleMedium)
                cartState.items.forEachIndexed { index, item ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        ProductIllustration(
                            imageName = item.product.imageUrl,
                            modifier = Modifier
                                .width(90.dp)
                                .aspectRatio(220f / 160f)
                                .clip(RoundedCornerShape(14.dp))
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${item.product.brand} ${item.product.name}",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
                            )
                            Text(
                                text = "${item.product.category} • ${item.product.subCategory}",
                                style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                            )
                            Text(
                                text = "Размер ${item.size}, ${item.quantity} шт.",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Text(
                            text = "${item.total.toInt()} ₽",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                    if (index != cartState.items.lastIndex) {
                        Divider(modifier = Modifier.padding(vertical = 8.dp))
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Итого", fontWeight = FontWeight.Bold)
                    Text("${cartState.subtotal.toInt()} ₽", fontWeight = FontWeight.Bold)
                }
            }
        }

        if (!message.isNullOrBlank()) {
            LaunchedEffect(message) {
                delay(1800)
                if (message.contains("оформ", ignoreCase = true)) {
                    onOrderSuccess()
                }
                onMessageShown()
            }
            Text(
                text = message,
                color = if (message.contains("ошиб", ignoreCase = true)) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
            )
        }

        Button(
            onClick = { onConfirm(address, selectedPayment) },
            enabled = cartState.items.isNotEmpty() && address.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Подтвердить заказ")
        }
    }
}
