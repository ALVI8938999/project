package com.example.magazinbuvi.domain.model

data class ProductFilter(
    val query: String = "",
    val brand: String? = null,
    val category: String? = null,
    val subCategory: String? = null,
    val size: Int? = null,
    val minPrice: Double? = null,
    val maxPrice: Double? = null,
    val onlyFeatured: Boolean = false
)
