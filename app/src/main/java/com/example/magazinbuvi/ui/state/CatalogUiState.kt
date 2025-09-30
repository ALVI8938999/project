package com.example.magazinbuvi.ui.state

import com.example.magazinbuvi.domain.model.HomeBanner
import com.example.magazinbuvi.domain.model.Product
import com.example.magazinbuvi.domain.model.ProductFilter

data class CatalogUiState(
    val products: List<Product> = emptyList(),
    val featured: List<Product> = emptyList(),
    val filter: ProductFilter = ProductFilter(),
    val brands: List<String> = emptyList(),
    val categories: List<String> = emptyList(),
    val subCategories: List<String> = emptyList(),
    val banners: List<HomeBanner> = emptyList()
)
