package com.example.pizzeriaapp.data.repository

import com.example.pizzeriaapp.data.model.Order
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class OrderRepository {
    private val db = FirebaseFirestore.getInstance()
    private val orderCollection = db.collection("orders")

    suspend fun placeOrder(order: Order) {
        orderCollection.add(order).await()
    }

    suspend fun getOrders(): List<Order> {
        return try {
            orderCollection.get().await().map { document ->
                document.toObject(Order::class.java).apply { id = document.id }
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun deleteOrder(orderId: String) {
        orderCollection.document(orderId).delete().await()
    }

    suspend fun updateOrder(order: Order) {
        orderCollection.document(order.id).set(order).await()
    }
}
