package com.example.magazinbuvi.domain.model

data class CartItem(
    val productId: Int,
    val size: Int,
    val quantity: Int
)

data class CartItemDetail(
    val product: Product,
    val size: Int,
    val quantity: Int,
    val price: Double
) {
    val total: Double get() = price * quantity
}
