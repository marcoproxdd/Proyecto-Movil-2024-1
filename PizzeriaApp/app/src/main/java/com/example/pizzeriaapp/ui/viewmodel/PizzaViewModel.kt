package com.example.pizzeriaapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.pizzeriaapp.model.Pizza
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PizzaViewModel : ViewModel() {
    private val _pizzas = MutableStateFlow<List<Pizza>>(emptyList())
    val pizzas: StateFlow<List<Pizza>> get() = _pizzas

    private val _cart = MutableStateFlow<List<Pizza>>(emptyList())
    val cart: StateFlow<List<Pizza>> get() = _cart

    init {
        // Simulación de datos
        _pizzas.value = listOf(
            Pizza("1", "Margherita", "Tomato, mozzarella, and basil", 8.99),
            Pizza("2", "Pepperoni", "Pepperoni, mozzarella, and tomato sauce", 9.99),
            Pizza("3", "BBQ Chicken", "Chicken, BBQ sauce, red onions, and cilantro", 10.99)
        )
    }

    fun addToCart(pizza: Pizza) {
        _cart.value = _cart.value + pizza
        saveCartToFirebase()
    }

    private fun saveCartToFirebase() {
        val db = Firebase.firestore
        val cartData = _cart.value.map { it.id }

        // Guardar los IDs de las pizzas en el carrito en Firestore
        db.collection("carts").document("user_cart")
            .set(mapOf("items" to cartData))
            .addOnSuccessListener { /* éxito */ }
            .addOnFailureListener { e -> /* manejar el error */ }
    }
}
