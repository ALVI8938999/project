package com.example.magazinbuvi.data.local.db

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun fromSizeList(value: List<Int>): String = value.joinToString(separator = ",")

    @TypeConverter
    fun toSizeList(value: String): List<Int> =
        value.takeIf { it.isNotBlank() }
            ?.split(',')
            ?.mapNotNull { it.trim().toIntOrNull() }
            ?: emptyList()
}
