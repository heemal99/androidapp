package com.example.milkman.viewmodel

import androidx.lifecycle.ViewModel
import com.example.milkman.model.ProductModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class ProductState(
    val products: List<ProductModel> = emptyList()
)

class ProductViewModel : ViewModel() {
    private val _productState = MutableStateFlow(ProductState())
    val productState: StateFlow<ProductState> = _productState
}