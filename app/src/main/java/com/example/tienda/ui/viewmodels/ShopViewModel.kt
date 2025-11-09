package com.example.tienda.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.asLiveData
import com.example.tienda.data.local.ProductEntity
import com.example.tienda.data.local.ProductRepository
import kotlinx.coroutines.launch

class ShopViewModel(private val repository: ProductRepository) : ViewModel() {

    // 🔹 Observa todos los productos en tiempo real
    val products = repository.getAllProductsFlow().asLiveData()

    // 🔹 Agregar un nuevo producto
    fun addProduct(name: String, price: Double, imageUrl: String) {
        viewModelScope.launch {
            val product = ProductEntity(
                name = name,
                price = price,
                imageUrl = imageUrl
            )
            repository.insertProduct(product)
        }
    }

    // 🔹 Actualizar un producto existente
    fun updateProduct(product: ProductEntity) {
        viewModelScope.launch {
            repository.updateProduct(product)
        }
    }

    // 🔹 Eliminar un producto
    fun deleteProduct(product: ProductEntity) {
        viewModelScope.launch {
            repository.deleteProduct(product)
        }
    }
}
