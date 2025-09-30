package com.example.magazinbuvi.domain.model

data class HomeBanner(
    val id: String,
    val title: String,
    val subtitle: String,
    val imageUrl: String,
    val background: String,
    val cta: String,
    val link: String? = null
)
