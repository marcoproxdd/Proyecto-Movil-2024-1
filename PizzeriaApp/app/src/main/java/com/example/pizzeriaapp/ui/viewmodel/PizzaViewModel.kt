package com.example.pizzeriaapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.data.model.Pizza
import com.example.pizzeriaapp.data.repository.FirestoreService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PizzaViewModel : ViewModel() {

    private val _pizzas = MutableStateFlow<List<Pizza>>(emptyList())
    val pizzas: StateFlow<List<Pizza>> get() = _pizzas

    init {
        fetchPizzas()
    }

    fun savePizza(pizza: Pizza) {
        viewModelScope.launch {
            FirestoreService.savePizza(pizza)
            fetchPizzas() // Refrescar la lista de pizzas después de guardar
        }
    }

    fun getPizza(id: String, callback: (Pizza?) -> Unit) {
        viewModelScope.launch {
            val pizza = FirestoreService.getPizza(id)
            callback(pizza)
        }
    }

    fun deletePizza(id: String) {
        viewModelScope.launch {
            FirestoreService.deletePizza(id)
            fetchPizzas() // Refrescar la lista de pizzas después de eliminar
        }
    }

    private fun fetchPizzas() {
        viewModelScope.launch {
            val pizzasList = FirestoreService.getAllPizzas()
            _pizzas.value = pizzasList
        }
    }
}
