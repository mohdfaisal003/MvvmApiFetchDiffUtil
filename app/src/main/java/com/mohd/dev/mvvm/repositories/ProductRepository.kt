package com.mohd.dev.mvvm.repositories

import com.mohd.dev.mvvm.pojos.Product
import com.mohd.dev.network.ApiServices
import com.mohd.dev.network.Result
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ProductRepository(private val api: ApiServices) {
    suspend fun fetchProducts(): Result<List<Product>> = withContext(Dispatchers.IO) {
        try {
            val list = api.getProducts()
            Result.Success(list)
        } catch (throwable: Throwable) {
            Result.Error(throwable)
        }
    }

    suspend fun fetchProduct(id: Int): Result<Product> = withContext(Dispatchers.IO) {
        try {
            val product = api.getProduct(id)
            Result.Success(product)
        } catch (throwable: Throwable) {
            Result.Error(throwable)
        }
    }
}