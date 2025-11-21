package com.aditya.cartapp.domain.repository

import com.aditya.cartapp.domain.model.Product
import com.aditya.cartapp.util.Result


interface ProductRepository {
    suspend fun getProducts(): Result<List<Product>>
}
