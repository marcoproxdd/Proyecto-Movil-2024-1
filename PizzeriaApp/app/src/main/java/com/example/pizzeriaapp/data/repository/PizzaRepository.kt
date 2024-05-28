package com.example.pizzeriaapp.data.repository
import com.example.pizzeriaapp.data.model.Pizza
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class PizzaRepository {
    private val db = FirebaseFirestore.getInstance()
    private val pizzaCollection = db.collection("pizzas")

    suspend fun getPizzas(): List<Pizza> {
        return try {
            pizzaCollection.get().await().map { document ->
                document.toObject(Pizza::class.java).apply { id = document.id }
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun addPizza(pizza: Pizza) {
        pizzaCollection.add(pizza).await()
    }

    suspend fun deletePizza(pizzaId: String) {
        pizzaCollection.document(pizzaId).delete().await()
    }

    suspend fun updatePizza(pizza: Pizza) {
        pizzaCollection.document(pizza.id).set(pizza).await()
    }
}
