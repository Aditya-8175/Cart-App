package com.aditya.cartapp.domain.usecase

import com.aditya.cartapp.domain.model.Product
import com.aditya.cartapp.domain.repository.ProductRepository
import com.aditya.cartapp.util.Result
import javax.inject.Inject

class GetProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(): Result<List<Product>> {
        return repository.getProducts()
    }
}
