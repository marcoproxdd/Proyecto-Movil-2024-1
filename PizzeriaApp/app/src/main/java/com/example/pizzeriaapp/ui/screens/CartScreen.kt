package com.example.pizzeriaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.pizzeriaapp.data.model.Order
import com.example.pizzeriaapp.viewmodel.CartViewModel

@Composable
fun CartScreen(navController: NavController, viewModel: CartViewModel) {

    val cartItems by viewModel.cartItems.collectAsState(initial = emptyList())

    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn {
            items(cartItems) { cartItem ->
                CartItemView(cartItem = cartItem, onRemove = {
                    viewModel.removeFromCart(cartItem)
                }, onIncrease = {
                    viewModel.increaseQuantity(cartItem)
                }, onDecrease = {
                    viewModel.decreaseQuantity(cartItem)
                })
            }
        }
        Button(
            onClick = { viewModel.placeOrder(cartItems) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text("Realizar Pedido")
        }
    }
}

@Composable
fun CartItemView(cartItem: Order, onRemove: () -> Unit, onIncrease: () -> Unit, onDecrease: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = cartItem.pizzaId)  // Aquí asumo que `pizzaId` es un identificador
        Text(text = "${cartItem.quantity}")
        Row {
            IconButton(onClick = onDecrease) { Icon(Icons.Default.Remove, contentDescription = null) }
            IconButton(onClick = onIncrease) { Icon(Icons.Default.Add, contentDescription = null) }
        }
        IconButton(onClick = onRemove) { Icon(Icons.Default.Delete, contentDescription = null) }
    }
}
