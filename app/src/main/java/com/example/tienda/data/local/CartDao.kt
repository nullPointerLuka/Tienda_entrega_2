package com.example.tienda.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.tienda.data.local.ProductEntity

@Dao
interface CartDao {

    @Insert
    suspend fun insert(product: ProductEntity)

    @Query("SELECT * FROM ProductEntity")
    suspend fun getAll(): List<ProductEntity>

    @Query("DELETE FROM ProductEntity WHERE id = :id")
    suspend fun deleteById(id: Long)
}
