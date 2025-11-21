package com.aditya.cartapp.domain.repository

import com.aditya.cartapp.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface CartRepository {
    fun getCartItems(): Flow<List<Product>>
    suspend fun addToCart(product: Product)
    suspend fun removeFromCart(productId: Int)
    suspend fun clearCart()
}
