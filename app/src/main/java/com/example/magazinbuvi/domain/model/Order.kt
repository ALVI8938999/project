package com.example.magazinbuvi.domain.model

data class Order(
    val id: Int,
    val userId: Int,
    val totalPrice: Double,
    val address: String,
    val status: String,
    val paymentMethod: String,
    val createdAt: Long,
    val items: List<OrderItem>
)

data class OrderItem(
    val product: Product,
    val size: Int,
    val quantity: Int,
    val price: Double
)
