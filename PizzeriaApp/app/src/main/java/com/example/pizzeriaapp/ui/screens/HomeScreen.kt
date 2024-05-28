package com.example.pizzeriaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.pizzeriaapp.viewmodel.PizzaViewModel

@Composable
fun HomeScreen(navController: NavHostController, pizzaViewModel: PizzaViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Bienvenido a la pantalla de inicio", style = MaterialTheme.typography.h5)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            navController.navigate("cart")
        }) {
            Text(text = "Ir al carrito")
        }
        // Puedes agregar más elementos aquí, por ejemplo, una lista de pizzas
    }
}
