package com.example.pizzeriaapp.data.model

data class Order(
    var id: String = "",
    val userId: String = "",
    val pizzaId: String = "",
    val quantity: Int = 0
)
