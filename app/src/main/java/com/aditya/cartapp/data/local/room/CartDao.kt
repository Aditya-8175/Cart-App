package com.aditya.cartapp.data.local.room

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {

    @Query("SELECT * FROM ProductTable")
    fun getAllCartItems(): Flow<List<ProductEntity>>

    @Upsert
    suspend fun insertCartItem(item: ProductEntity)

    @Query("DELETE FROM ProductTable WHERE id = :productId")
    suspend fun removeCartItem(productId: Int)

    @Query("DELETE FROM ProductTable")
    suspend fun clearCart()

}