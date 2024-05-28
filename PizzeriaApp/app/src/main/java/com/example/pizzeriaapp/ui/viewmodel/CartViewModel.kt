package com.example.pizzeriaapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.data.model.Order
import com.example.pizzeriaapp.data.repository.OrderRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CartViewModel : ViewModel() {
    private val repository = OrderRepository()
    private val _cartItems = MutableStateFlow<List<Order>>(emptyList())
    val cartItems: StateFlow<List<Order>> get() = _cartItems

    fun addToCart(order: Order) {
        val currentList = _cartItems.value.toMutableList()
        currentList.add(order)
        _cartItems.value = currentList
    }

    fun removeFromCart(order: Order) {
        val currentList = _cartItems.value.toMutableList()
        currentList.remove(order)
        _cartItems.value = currentList
    }

    fun increaseQuantity(order: Order) {
        val currentList = _cartItems.value.toMutableList()
        val index = currentList.indexOf(order)
        if (index != -1) {
            val updatedOrder = currentList[index].copy(quantity = currentList[index].quantity + 1)
            currentList[index] = updatedOrder
            _cartItems.value = currentList
        }
    }

    fun decreaseQuantity(order: Order) {
        val currentList = _cartItems.value.toMutableList()
        val index = currentList.indexOf(order)
        if (index != -1 && currentList[index].quantity > 1) {
            val updatedOrder = currentList[index].copy(quantity = currentList[index].quantity - 1)
            currentList[index] = updatedOrder
            _cartItems.value = currentList
        } else if (index != -1 && currentList[index].quantity == 1) {
            currentList.removeAt(index)
            _cartItems.value = currentList
        }
    }

    fun placeOrder(cartItems: List<Order>) {
        viewModelScope.launch {
            cartItems.forEach { order ->
                repository.placeOrder(order)
            }
            _cartItems.value = emptyList()  // Clear the cart after placing the order
        }
    }
}
