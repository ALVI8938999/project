package com.example.magazinbuvi.domain.model

data class Product(
    val id: Int,
    val name: String,
    val brand: String,
    val price: Double,
    val description: String,
    val color: String,
    val category: String,
    val subCategory: String,
    val imageUrl: String,
    val sizes: List<Int>,
    val isFeatured: Boolean
)
