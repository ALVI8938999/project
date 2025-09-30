package com.example.magazinbuvi.data.local.entity

import androidx.room.Entity

@Entity(tableName = "cart_items", primaryKeys = ["userId", "productId", "size"])
data class CartItemEntity(
    val userId: Int,
    val productId: Int,
    val size: Int,
    val quantity: Int
)
