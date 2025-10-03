package com.mohd.dev.mvvm

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.mohd.dev.databinding.RvItemProductBinding
import com.mohd.dev.mvvm.pojos.Product

class ProductAdapter(private val onClick: (Product) -> Unit) :
    ListAdapter<Product, ProductAdapter.ProductViewHolder>(ProductDiffCallBack()) {
    class ProductViewHolder(
        private val binding: RvItemProductBinding,
        val onClick: (Product) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        private var currentProduct: Product? = null

        init {
            binding.root.setOnClickListener {
                currentProduct?.let { onClick(it) }
            }
        }

        fun bind(product: Product) {
            currentProduct = product
            binding.titleText.text = product.title
            binding.priceText.text = "₹ ${product.price}"
            Glide.with(binding.imageView.context)
                .load(product.image)
                .into(binding.imageView)
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {
        val binding =
            RvItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding, onClick)
    }

    override fun onBindViewHolder(
        holder: ProductViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }
}

open class ProductDiffCallBack : DiffUtil.ItemCallback<Product>() {
    override fun areItemsTheSame(
        oldItem: Product,
        newItem: Product
    ): Boolean = oldItem.id == newItem.id

    override fun areContentsTheSame(
        oldItem: Product,
        newItem: Product
    ): Boolean = oldItem == newItem
}
