package com.example.magazinbuvi.domain.model

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val phone: String,
    val address: String,
    val isAdmin: Boolean
)
