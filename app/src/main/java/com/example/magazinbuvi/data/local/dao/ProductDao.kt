package com.example.magazinbuvi.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.magazinbuvi.data.local.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(product: ProductEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(products: List<ProductEntity>)

    @Update
    suspend fun update(product: ProductEntity)

    @Delete
    suspend fun delete(product: ProductEntity)

    @Query("SELECT * FROM products WHERE id = :id LIMIT 1")
    suspend fun getById(id: Int): ProductEntity?

    @Query("SELECT * FROM products ORDER BY isFeatured DESC, category ASC, subCategory ASC, name ASC")
    fun observeAll(): Flow<List<ProductEntity>>

    @Query("SELECT DISTINCT brand FROM products ORDER BY brand")
    suspend fun getBrands(): List<String>

    @Query("SELECT DISTINCT category FROM products ORDER BY category")
    suspend fun getCategories(): List<String>

    @Query("SELECT DISTINCT subCategory FROM products ORDER BY subCategory")
    suspend fun getSubCategories(): List<String>

    @Query("SELECT COUNT(*) FROM products")
    suspend fun count(): Int
}
