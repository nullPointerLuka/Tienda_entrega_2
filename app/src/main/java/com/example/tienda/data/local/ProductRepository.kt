package com.example.tienda.data.local

import kotlinx.coroutines.flow.Flow

class ProductRepository(private val productDao: ProductDao) {


    fun getAllProductsFlow(): Flow<List<ProductEntity>> = productDao.getAllProductsFlow()

    suspend fun getAllProductsList(): List<ProductEntity> = productDao.getAllProductsList()


    suspend fun insertAll(products: List<ProductEntity>) = productDao.insertAll(products)


    suspend fun insertProduct(product: ProductEntity) = productDao.insert(product)


    suspend fun updateProduct(product: ProductEntity) = productDao.updateProduct(product)


    suspend fun deleteProduct(product: ProductEntity) = productDao.deleteProduct(product)


    suspend fun getProductById(id: Long): ProductEntity? = productDao.getProductById(id)
}
