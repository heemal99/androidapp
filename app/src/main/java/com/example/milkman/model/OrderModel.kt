package com.example.milkman.model

data class OrderModel(
    val id: String = "",
    val items: List<ProductModel> = emptyList(),
    val totalPrice: Double = 0.0
)