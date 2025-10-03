package com.mohd.dev

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.mohd.dev.databinding.ActivityMainBinding
import com.mohd.dev.mvvm.ProductAdapter
import com.mohd.dev.mvvm.repositories.ProductRepository
import com.mohd.dev.mvvm.viewmodels.ProductViewModel
import com.mohd.dev.mvvm.viewmodels.ProductViewModelFactory
import com.mohd.dev.network.NetworkModule
import com.mohd.dev.network.Result

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val repository by lazy { ProductRepository(NetworkModule.api) }
    private val viewModel by lazy {
        ViewModelProvider(this, ProductViewModelFactory(repository, application)).get(
            ProductViewModel::class.java
        )
    }

    private val adapter by lazy {
        ProductAdapter { product ->
            Toast.makeText(this, product.title, Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        binding.swipeLayout.setOnRefreshListener {
            viewModel.fetchProducts()
        }

        observeViewModel()
        viewModel.loadProductIfNeeded()
    }

    private fun observeViewModel() {
        viewModel.products.observe(this) { result ->
            when (result) {
                is Result.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                }

                is Result.Success -> {
                    binding.progressBar.visibility = View.GONE
                    binding.swipeLayout.isRefreshing = false
                    adapter.submitList(result.data)
                }

                is Result.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.swipeLayout.isRefreshing = false
                    Toast.makeText(this, "Error: ${result.throwable.message}", Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }
    }
}