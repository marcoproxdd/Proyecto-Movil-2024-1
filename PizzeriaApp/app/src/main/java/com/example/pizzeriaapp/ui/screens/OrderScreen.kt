package com.example.pizzeriaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.pizzeriaapp.data.model.Order
import com.example.pizzeriaapp.viewmodel.OrderViewModel

@Composable
fun OrderScreen(navController: NavController, viewModel: OrderViewModel) {
    var orderId by remember { mutableStateOf("") }
    var userId by remember { mutableStateOf("") }
    var pizzaId by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    var order by remember { mutableStateOf<Order?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var isLoading by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Gestión de Órdenes", style = MaterialTheme.typography.h5)
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = orderId,
            onValueChange = { orderId = it },
            label = { Text("Order ID") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = userId,
            onValueChange = { userId = it },
            label = { Text("User ID") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = pizzaId,
            onValueChange = { pizzaId = it },
            label = { Text("Pizza ID") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = quantity,
            onValueChange = { quantity = it },
            label = { Text("Quantity") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                isLoading = true
                viewModel.saveOrder(Order(orderId, userId, pizzaId, quantity.toInt()))
                isLoading = false
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Order")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                isLoading = true
                viewModel.getOrder(orderId) {
                    order = it
                    isLoading = false
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Load Order")
        }
        Spacer(modifier = Modifier.height(16.dp))
        order?.let {
            Text("Loaded Order: User ID = ${it.userId}, Pizza ID = ${it.pizzaId}, Quantity = ${it.quantity}")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                isLoading = true
                viewModel.deleteOrder(orderId)
                isLoading = false
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Delete Order")
        }
        errorMessage?.let {
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = it, color = MaterialTheme.colors.error)
        }
    }
}
