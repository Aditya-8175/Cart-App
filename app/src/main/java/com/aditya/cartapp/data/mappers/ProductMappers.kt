package com.aditya.cartapp.data.mappers

import com.aditya.cartapp.data.local.room.ProductEntity
import com.aditya.cartapp.domain.model.Product

fun ProductEntity.toProduct(): Product {
    return Product(
        id = id,
        title = title,
        description = description,
        price = price
    )
}


fun Product.toProductEntity(): ProductEntity {
    return ProductEntity(
        id = id,
        title = title,
        description = description,
        price = price
    )
}