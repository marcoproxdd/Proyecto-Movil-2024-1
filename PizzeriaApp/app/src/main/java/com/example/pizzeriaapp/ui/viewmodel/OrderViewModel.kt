package com.example.pizzeriaapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.data.model.Order
import com.example.pizzeriaapp.data.repository.OrderRepository
import kotlinx.coroutines.launch

class OrderViewModel : ViewModel() {
    private val repository = OrderRepository()
    val orders = mutableListOf<Order>()

    fun fetchOrders(onComplete: () -> Unit) {
        viewModelScope.launch {
            val fetchedOrders = repository.getOrders()
            orders.clear()
            orders.addAll(fetchedOrders)
            onComplete()
        }
    }

    fun placeOrder(order: Order, onComplete: () -> Unit) {
        viewModelScope.launch {
            repository.placeOrder(order)
            onComplete()
        }
    }

    fun deleteOrder(orderId: String, onComplete: () -> Unit) {
        viewModelScope.launch {
            repository.deleteOrder(orderId)
            onComplete()
        }
    }

    fun updateOrder(order: Order, onComplete: () -> Unit) {
        viewModelScope.launch {
            repository.updateOrder(order)
            onComplete()
        }
    }
}
