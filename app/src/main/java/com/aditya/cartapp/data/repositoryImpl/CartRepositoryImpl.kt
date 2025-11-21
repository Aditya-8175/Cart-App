package com.aditya.cartapp.data.repositoryImpl

import com.aditya.cartapp.data.local.room.CartDao
import com.aditya.cartapp.data.mappers.toProduct
import com.aditya.cartapp.data.mappers.toProductEntity
import com.aditya.cartapp.domain.model.Product
import com.aditya.cartapp.domain.repository.CartRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CartRepositoryImpl(
    private val cartDao: CartDao
) : CartRepository {

    override fun getCartItems(): Flow<List<Product>> =
         cartDao.getAllCartItems().map { it.map { it.toProduct() } }


    override suspend fun addToCart(product: Product) {
        cartDao.insertCartItem(product.toProductEntity())
    }

    override suspend fun removeFromCart(productId: Int) {
        cartDao.removeCartItem(productId)
    }

    override suspend fun clearCart() {
        cartDao.clearCart()
    }

}
