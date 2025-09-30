package com.example.magazinbuvi.data.local.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.magazinbuvi.data.local.dao.CartDao
import com.example.magazinbuvi.data.local.dao.OrderDao
import com.example.magazinbuvi.data.local.dao.ProductDao
import com.example.magazinbuvi.data.local.dao.UserDao
import com.example.magazinbuvi.data.local.entity.CartItemEntity
import com.example.magazinbuvi.data.local.entity.OrderEntity
import com.example.magazinbuvi.data.local.entity.OrderItemEntity
import com.example.magazinbuvi.data.local.entity.ProductEntity
import com.example.magazinbuvi.data.local.entity.UserEntity

@Database(
    entities = [
        UserEntity::class,
        ProductEntity::class,
        CartItemEntity::class,
        OrderEntity::class,
        OrderItemEntity::class
    ],
    version = 4,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class MagazinbuviDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun productDao(): ProductDao
    abstract fun cartDao(): CartDao
    abstract fun orderDao(): OrderDao

    companion object {
        fun build(context: Context): MagazinbuviDatabase =
            Room.databaseBuilder(
                context.applicationContext,
                MagazinbuviDatabase::class.java,
                "magazinbuvi.db"
            ).fallbackToDestructiveMigration().build()
    }
}
