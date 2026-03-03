package com.example.milkman.viewmodel

import androidx.lifecycle.ViewModel
import com.example.milkman.model.OrderModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class OrderState(
    val orders: List<OrderModel> = emptyList()
)

class OrderViewModel : ViewModel() {
    private val _orderState = MutableStateFlow(OrderState())
    val orderState: StateFlow<OrderState> = _orderState
}