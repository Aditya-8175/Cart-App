package com.aditya.cartapp.di

import android.content.Context
import androidx.room.Room
import com.aditya.cartapp.data.local.room.CartDao
import com.aditya.cartapp.data.local.room.CartDatabase
import com.aditya.cartapp.data.remote.EcommerceApi
import com.aditya.cartapp.data.repositoryImpl.CartRepositoryImpl
import com.aditya.cartapp.data.repositoryImpl.ProductRepositoryImpl
import com.aditya.cartapp.domain.repository.CartRepository
import com.aditya.cartapp.domain.repository.ProductRepository
import com.aditya.cartapp.util.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun providesRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    }

    @Provides
    @Singleton
    fun provideCartApi( retrofit: Retrofit): EcommerceApi {
        return retrofit.create(EcommerceApi::class.java)
    }

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): CartDatabase {
        return Room.databaseBuilder(
            context,
            CartDatabase::class.java,
            "CartDb"
        ).build()

    }
    @Provides
    @Singleton
    fun provideDao(database: CartDatabase): CartDao {
        return database.cartDao()
    }


    @Provides
    @Singleton
    fun provideCartRepo(cartDao: CartDao): CartRepository{
        return CartRepositoryImpl(cartDao)
    }


    @Provides
    @Singleton
    fun provideProductRepo(ecommerceApi: EcommerceApi): ProductRepository {
        return ProductRepositoryImpl(ecommerceApi)
    }





}