package com.example.tienda.models

data class Order(
    val imageResId: Int,
    val name: String,
    val price: Double,
    var quantity: Int
)
