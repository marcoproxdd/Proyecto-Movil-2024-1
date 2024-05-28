package com.example.pizzeriaapp.data.repository

import com.example.pizzeriaapp.data.model.Beverage
import com.example.pizzeriaapp.data.model.Order
import com.example.pizzeriaapp.data.model.Pizza
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

object FirestoreService {
    private val db = FirebaseFirestore.getInstance()

    // Pizzas
    suspend fun savePizza(pizza: Pizza) {
        db.collection("Pizzas").document(pizza.id).set(pizza).await()
    }

    suspend fun getPizza(id: String): Pizza? {
        return db.collection("Pizzas").document(id).get().await().toObject(Pizza::class.java)
    }

    suspend fun deletePizza(id: String) {
        db.collection("Pizzas").document(id).delete().await()
    }

    suspend fun getAllPizzas(): List<Pizza> {
        return try {
            db.collection("Pizzas").get().await().toObjects(Pizza::class.java)
        } catch (e: Exception) {
            emptyList()
        }
    }

    // Beverages
    suspend fun saveBeverage(beverage: Beverage) {
        db.collection("Beverages").document(beverage.id).set(beverage).await()
    }

    suspend fun getBeverage(id: String): Beverage? {
        return db.collection("Beverages").document(id).get().await().toObject(Beverage::class.java)
    }

    suspend fun deleteBeverage(id: String) {
        db.collection("Beverages").document(id).delete().await()
    }

    suspend fun getAllBeverages(): List<Beverage> {
        return try {
            db.collection("Beverages").get().await().toObjects(Beverage::class.java)
        } catch (e: Exception) {
            emptyList()
        }
    }

    // Orders
    suspend fun saveOrder(order: Order) {
        db.collection("Orders").document(order.id).set(order).await()
    }

    suspend fun getOrder(id: String): Order? {
        return db.collection("Orders").document(id).get().await().toObject(Order::class.java)
    }

    suspend fun deleteOrder(id: String) {
        db.collection("Orders").document(id).delete().await()
    }

    suspend fun getAllOrders(): List<Order> {
        return try {
            db.collection("Orders").get().await().toObjects(Order::class.java)
        } catch (e: Exception) {
            emptyList()
        }
    }
}
