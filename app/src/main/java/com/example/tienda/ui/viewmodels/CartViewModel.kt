package com.example.tienda.ui.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.tienda.data.local.ProductEntity

class CartViewModel : ViewModel() {

    val cartItems = MutableLiveData<MutableList<ProductEntity>>(mutableListOf())

    fun addToCart(product: ProductEntity) {
        val current = cartItems.value ?: mutableListOf()

        val existing = current.find { it.id == product.id }
        if (existing != null) {
            val index = current.indexOf(existing)
            val updated = existing.copy(quantity = existing.quantity + 1)
            current[index] = updated
        } else {
            current.add(product.copy(quantity = 1))
        }

        cartItems.value = current
    }

    fun removeFromCart(product: ProductEntity) {
        val current = cartItems.value ?: return
        current.remove(product)
        cartItems.value = current
    }

    fun clearCart() {
        cartItems.value = mutableListOf()
    }

    fun getTotal(): Double {
        return cartItems.value?.sumOf { it.price * it.quantity } ?: 0.0
    }
}
