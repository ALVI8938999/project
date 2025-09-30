package com.example.magazinbuvi.ui.state

import com.example.magazinbuvi.domain.model.CartItemDetail

data class CartUiState(
    val items: List<CartItemDetail> = emptyList()
) {
    val subtotal: Double get() = items.sumOf { it.total }
}
