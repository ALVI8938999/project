package com.example.magazinbuvi.ui.state

import com.example.magazinbuvi.domain.model.Order
import com.example.magazinbuvi.domain.model.Product
import com.example.magazinbuvi.domain.model.User

data class AdminUiState(
    val products: List<Product> = emptyList(),
    val orders: List<Order> = emptyList(),
    val users: List<User> = emptyList()
)
