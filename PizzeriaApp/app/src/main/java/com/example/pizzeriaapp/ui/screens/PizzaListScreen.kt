package com.example.pizzeriaapp.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.pizzeriaapp.model.Pizza
import com.example.pizzeriaapp.viewmodel.PizzaViewModel

@SuppressLint("UnusedMaterialScaffoldPaddingParameter")
@Composable
fun PizzaListScreen(navController: NavHostController, pizzaViewModel: PizzaViewModel) {
    val pizzas by pizzaViewModel.pizzas.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Lista de Pizzas") })
        }
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(pizzas) { pizza ->
                PizzaItem(pizza = pizza, onAddToCart = { pizzaViewModel.addToCart(pizza) })
            }
        }
    }
}

@Composable
fun PizzaItem(pizza: Pizza, onAddToCart: (Pizza) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = 4.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = pizza.name, style = MaterialTheme.typography.h6)
            Text(text = pizza.description, style = MaterialTheme.typography.body2)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Precio: $${pizza.price}", style = MaterialTheme.typography.body1)
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { onAddToCart(pizza) }) {
                Text("Agregar al carrito")
            }
        }
    }
}
