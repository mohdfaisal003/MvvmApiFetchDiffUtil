package com.mohd.dev.network

import com.mohd.dev.mvvm.pojos.Product
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiServices {

    @GET("products")
    suspend fun getProducts(): List<Product>

    @GET("products/{id}")
    suspend fun getProduct(@Path("id") id: Int): Product
}