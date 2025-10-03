package com.mohd.dev.mvvm.pojos

data class Rating(val rate: Double, val count: Int)

data class Product(
    val id: Int,
    val title: String,
    val price: String,
    val description: String,
    val category: String,
    val image: String,
    val rating: Rating
)
