package com.example.pizzeriaapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.data.model.Beverage
import com.example.pizzeriaapp.data.repository.FirestoreService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class BeverageViewModel : ViewModel() {
    private val _beverages = MutableStateFlow<List<Beverage>>(emptyList())
    val beverages: StateFlow<List<Beverage>> get() = _beverages

    init {
        fetchBeverages()
    }

    fun saveBeverage(beverage: Beverage) {
        viewModelScope.launch {
            FirestoreService.saveBeverage(beverage)
            fetchBeverages() // Refrescar la lista de bebidas después de guardar
        }
    }

    fun getBeverage(id: String, callback: (Beverage?) -> Unit) {
        viewModelScope.launch {
            val beverage = FirestoreService.getBeverage(id)
            callback(beverage)
        }
    }

    fun deleteBeverage(id: String) {
        viewModelScope.launch {
            FirestoreService.deleteBeverage(id)
            fetchBeverages() // Refrescar la lista de bebidas después de eliminar
        }
    }

    private fun fetchBeverages() {
        viewModelScope.launch {
            val beveragesList = FirestoreService.getAllBeverages()
            _beverages.value = beveragesList
        }
    }
}
