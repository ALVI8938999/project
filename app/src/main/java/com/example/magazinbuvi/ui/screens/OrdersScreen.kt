package com.example.magazinbuvi.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.magazinbuvi.domain.model.Order
import com.example.magazinbuvi.ui.state.OrdersUiState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun OrdersScreen(state: OrdersUiState) {
    Column(modifier = Modifier.padding(24.dp)) {
        Text(
            text = "Мои заказы",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
        )
        Spacer(modifier = Modifier.height(16.dp))

        if (state.orders.isEmpty()) {
            Text(
                text = "Вы ещё не оформляли заказы",
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                items(state.orders) { order ->
                    OrderCard(order)
                }
            }
        }
    }
}

@Composable
private fun OrderCard(order: Order) {
    val dateFormat = rememberDateFormatter()
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("Заказ #${order.id}", fontWeight = FontWeight.Bold)
                    Text(dateFormat.format(Date(order.createdAt)), style = MaterialTheme.typography.bodySmall)
                }
                AssistChip(onClick = {}, label = { Text(order.status) })
            }
            Divider()
            order.items.forEach { item ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(item.product.name, style = MaterialTheme.typography.bodyLarge)
                        Text(
                            "${item.product.category} • ${item.product.subCategory}",
                            style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                        )
                        Text("Размер ${item.size}, ${item.quantity} шт.", style = MaterialTheme.typography.bodySmall)
                    }
                    Text("${(item.price * item.quantity).toInt()} ₽", fontWeight = FontWeight.Bold)
                }
            }
            Divider()
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Адрес доставки", style = MaterialTheme.typography.bodySmall)
                Text(order.address, style = MaterialTheme.typography.bodySmall)
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Итого", fontWeight = FontWeight.Bold)
                Text("${order.totalPrice.toInt()} ₽", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun rememberDateFormatter(): SimpleDateFormat =
    remember { SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()) }
