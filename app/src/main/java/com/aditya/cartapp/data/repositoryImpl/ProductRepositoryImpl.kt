package com.aditya.cartapp.data.repositoryImpl

import android.util.Log
import com.aditya.cartapp.data.remote.EcommerceApi
import com.aditya.cartapp.domain.model.Product
import com.aditya.cartapp.domain.repository.ProductRepository
import  com.aditya.cartapp.util.Result

class ProductRepositoryImpl(
    private val ecommerceApi: EcommerceApi
) : ProductRepository {

    override suspend fun getProducts(): Result<List<Product>> {
        return try {
            Log.d("ProductRepository", "Fetching products from API")
            val response = ecommerceApi.getProducts()
            Log.d("ProductRepository", "Received ${response.size} products")
            Result.Success(response)
        } catch (e: Exception) {
            Log.e("ProductRepository", "Error fetching products: ${e.message}", e)
            Result.Failure(e.localizedMessage ?: "Unknown error occurred")
        }
    }

}
