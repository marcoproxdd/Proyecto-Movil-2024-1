package com.example.pizzeriaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.pizzeriaapp.ui.navigation.NavGraph
import com.example.pizzeriaapp.viewmodel.CartViewModel
import com.example.pizzeriaapp.viewmodel.PizzaViewModel
import com.example.pizzeriaapp.viewmodel.UserViewModel
import com.example.pizzeriaapp.viewmodel.BeverageViewModel
import com.example.pizzeriaapp.viewmodel.OrderViewModel
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()
            val userViewModel: UserViewModel = viewModel()
            val pizzaViewModel: PizzaViewModel = viewModel()
            val cartViewModel: CartViewModel = viewModel()
            val beverageViewModel: BeverageViewModel = viewModel()
            val orderViewModel: OrderViewModel = viewModel()

            LaunchedEffect(Unit) {
                // Cerrar sesión automáticamente al abrir la aplicación
                val auth = Firebase.auth
                auth.signOut()
                // Redirigir siempre a la pantalla de inicio de sesión
                navController.navigate("login") {
                    popUpTo("home") { inclusive = true }
                }
            }

            NavGraph(
                navController = navController,
                userViewModel = userViewModel,
                pizzaViewModel = pizzaViewModel,
                cartViewModel = cartViewModel,
                beverageViewModel = beverageViewModel,
                orderViewModel = orderViewModel
            )
        }
    }
}
