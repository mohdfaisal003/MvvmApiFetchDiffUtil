package com.mohd.dev.mvvm.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mohd.dev.mvvm.pojos.Product
import com.mohd.dev.mvvm.repositories.ProductRepository
import com.mohd.dev.network.Result
import kotlinx.coroutines.launch

class ProductViewModel(private val repository: ProductRepository, application: Application): AndroidViewModel(application) {
    private val _products = MutableLiveData<Result<List<Product>>>()
    val products: LiveData<Result<List<Product>>> = _products

    private val _selectedProduct = MutableLiveData<Result<Product>>()
    val selectedProduct: LiveData<Result<Product>> = _selectedProduct

    fun loadProductIfNeeded() {
        if (_products.value == null || _products.value is Result.Error) {
            fetchProducts()
        }
    }

    fun fetchProducts() {
        _products.value = Result.Loading
        viewModelScope.launch {
            _products.value = repository.fetchProducts()
        }
    }

    fun fetchProductById(id: Int) {
        _selectedProduct.value = Result.Loading
        viewModelScope.launch {
            _selectedProduct.value = repository.fetchProduct(id)
        }
    }
}

class ProductViewModelFactory(private val repo: ProductRepository,private val application: Application): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProductViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProductViewModel(repo, application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel Class")
    }
}