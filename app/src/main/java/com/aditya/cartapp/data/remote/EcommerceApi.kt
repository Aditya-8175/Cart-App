package com.aditya.cartapp.data.remote

import com.aditya.cartapp.domain.model.Product
import retrofit2.http.GET

interface EcommerceApi {

    @GET("/products")
    suspend fun getProducts(): List<Product>

}