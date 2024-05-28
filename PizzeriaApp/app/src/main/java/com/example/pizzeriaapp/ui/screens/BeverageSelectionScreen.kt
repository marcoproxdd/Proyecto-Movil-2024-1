package com.example.pizzeriaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.pizzeriaapp.data.model.Beverage
import com.example.pizzeriaapp.viewmodel.BeverageViewModel

@Composable
fun BeverageSelectionScreen(navController: NavController, viewModel: BeverageViewModel) {
    val beverages by viewModel.beverages.collectAsState(initial = emptyList())
    val selectedBeverages = remember { mutableStateListOf<Beverage>() }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        LazyColumn {
            items(beverages) { beverage ->
                BeverageItemView(beverage = beverage, onAdd = { selectedBeverages.add(beverage) })
            }
        }
        Button(
            onClick = {
                navController.navigate("cart") {
                    popUpTo("beverageList") { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        ) {
            Text("Agregar al Carrito")
        }
    }
}

@Composable
fun BeverageItemView(beverage: Beverage, onAdd: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = beverage.name)
        Text(text = "${beverage.price}")
        Button(onClick = onAdd) {
            Text("Agregar")
        }
    }
}
