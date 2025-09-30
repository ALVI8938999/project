package com.example.magazinbuvi.ui.state

import com.example.magazinbuvi.domain.model.Order

data class OrdersUiState(
    val orders: List<Order> = emptyList()
)
