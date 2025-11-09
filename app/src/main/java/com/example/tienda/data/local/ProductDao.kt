package com.example.tienda.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow


import androidx.room.*

@Dao
interface ProductDao {

    @Query("SELECT * FROM ProductEntity")
    fun getAllProductsFlow(): Flow<List<ProductEntity>>

    @Query("SELECT * FROM ProductEntity")
    suspend fun getAllProductsList(): List<ProductEntity>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(product: ProductEntity)

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertAll(products: List<ProductEntity>)


    @Update
    suspend fun updateProduct(product: ProductEntity)

    @Delete
    suspend fun deleteProduct(product: ProductEntity)

    @Query("SELECT * FROM ProductEntity WHERE id = :id LIMIT 1")
    suspend fun getProductById(id: Long): ProductEntity?
}
