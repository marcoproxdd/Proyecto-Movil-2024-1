package com.example.pizzeriaapp.data.repository

import com.example.pizzeriaapp.data.model.Beverage
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class BeverageRepository {
    private val db = FirebaseFirestore.getInstance()
    private val beverageCollection = db.collection("Beverage")

    suspend fun getAllBeverages(): List<Beverage> {
        return try {
            beverageCollection.get().await().toObjects(Beverage::class.java)
        } catch (e: Exception) {
            emptyList()
        }
    }
}
