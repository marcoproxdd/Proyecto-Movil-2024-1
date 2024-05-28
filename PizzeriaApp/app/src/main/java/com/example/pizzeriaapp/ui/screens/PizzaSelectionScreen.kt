package com.example.pizzeriaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.pizzeriaapp.data.model.Pizza
import com.example.pizzeriaapp.viewmodel.PizzaViewModel

@Composable
fun PizzaSelectionScreen(navController: NavController, viewModel: PizzaViewModel) {
    val pizzas by viewModel.pizzas.collectAsState(initial = emptyList())
    val selectedPizzas = remember { mutableStateListOf<Pizza>() }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        LazyColumn {
            items(pizzas) { pizza ->
                PizzaItemView(pizza = pizza, onAdd = { selectedPizzas.add(pizza) })
            }
        }
        Button(
            onClick = {
                navController.navigate("cart") {
                    popUpTo("pizzaList") { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        ) {
            Text("Agregar al Carrito")
        }
    }
}

@Composable
fun PizzaItemView(pizza: Pizza, onAdd: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = pizza.name)
        Text(text = "${pizza.price}")
        Button(onClick = onAdd) {
            Text("Agregar")
        }
    }
}
