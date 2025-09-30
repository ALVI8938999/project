package com.example.magazinbuvi.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val brand: String,
    val price: Double,
    val description: String,
    val color: String,
    val category: String,
    val subCategory: String,
    val imageUrl: String,
    val sizes: List<Int>,
    val isFeatured: Boolean = false
)
