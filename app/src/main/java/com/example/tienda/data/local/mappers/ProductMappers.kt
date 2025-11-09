package com.example.tienda.data.local.mappers

import com.example.tienda.data.local.ProductEntity
import com.example.tienda.models.Product

fun Product.toEntity(): ProductEntity =
    ProductEntity(
        id = this.id,
        name = this.name,
        price = this.price,
        imageUrl = this.imageUrl
    )

fun ProductEntity.toDomain(): Product =
    Product(
        id = this.id,
        name = this.name,
        price = this.price,
        imageUrl = this.imageUrl
    )
