package com.example.pizzeriaapp.data.repository

import com.example.pizzeriaapp.data.model.User
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class UserRepository {
    private val db = FirebaseFirestore.getInstance()
    private val userCollection = db.collection("users")

    suspend fun getUsers(): List<User> {
        return try {
            userCollection.get().await().map { document ->
                document.toObject(User::class.java).apply { id = document.id }
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun addUser(user: User) {
        userCollection.add(user).await()
    }

    suspend fun deleteUser(userId: String) {
        userCollection.document(userId).delete().await()
    }

    suspend fun updateUser(user: User) {
        userCollection.document(user.id).set(user).await()
    }
}
