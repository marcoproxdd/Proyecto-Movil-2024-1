package com.example.pizzeriaapp.data.model

import com.google.firebase.firestore.DocumentId

data class Beverage(
    @DocumentId val id: String = "",
    val name: String = "",
    val price: Double = 0.0,
    val size: String = ""
)