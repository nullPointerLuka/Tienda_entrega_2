package com.example.tienda.data.local

import com.example.tienda.data.local.CartDao
import com.example.tienda.data.local.ProductEntity

class CartRepository(private val dao: CartDao) {

    suspend fun addProduct(entity: ProductEntity) = dao.insert(entity)

    suspend fun getAllProducts(): List<ProductEntity> = dao.getAll()

    suspend fun removeProduct(id: Long) = dao.deleteById(id)
}
