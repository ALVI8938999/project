package com.example.magazinbuvi.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val totalPrice: Double,
    val address: String,
    val status: String,
    val paymentMethod: String,
    val createdAt: Long
)
