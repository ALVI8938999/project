package com.example.magazinbuvi.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.magazinbuvi.data.local.entity.CartItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: CartItemEntity)

    @Query("SELECT * FROM cart_items WHERE userId = :userId")
    fun observeCart(userId: Int): Flow<List<CartItemEntity>>

    @Query("DELETE FROM cart_items WHERE userId = :userId AND productId = :productId AND size = :size")
    suspend fun deleteItem(userId: Int, productId: Int, size: Int)

    @Query("DELETE FROM cart_items WHERE userId = :userId")
    suspend fun clearCart(userId: Int)
}
