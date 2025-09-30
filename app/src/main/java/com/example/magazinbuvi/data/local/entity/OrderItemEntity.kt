package com.example.magazinbuvi.data.local.entity

import androidx.room.Entity

@Entity(tableName = "order_items", primaryKeys = ["orderId", "productId", "size"])
data class OrderItemEntity(
    val orderId: Int,
    val productId: Int,
    val size: Int,
    val quantity: Int,
    val price: Double
)
