package com.example.pizzeriaapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.data.model.Order
import com.example.pizzeriaapp.data.repository.FirestoreService
import kotlinx.coroutines.launch

class OrderViewModel : ViewModel() {

    fun saveOrder(order: Order) {
        viewModelScope.launch {
            try {
                FirestoreService.saveOrder(order)
            } catch (e: Exception) {
                // Manejar el error
            }
        }
    }

    fun getOrder(id: String, callback: (Order?) -> Unit) {
        viewModelScope.launch {
            try {
                val order = FirestoreService.getOrder(id)
                callback(order)
            } catch (e: Exception) {
                // Manejar el error
                callback(null)
            }
        }
    }

    fun deleteOrder(id: String) {
        viewModelScope.launch {
            try {
                FirestoreService.deleteOrder(id)
            } catch (e: Exception) {
                // Manejar el error
            }
        }
    }
}
