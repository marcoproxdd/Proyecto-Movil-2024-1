package com.example.pizzeriaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.rememberNavController
import com.example.pizzeriaapp.ui.navigation.NavGraph
import com.example.pizzeriaapp.viewmodel.CartViewModel
import com.example.pizzeriaapp.viewmodel.PizzaViewModel
import com.example.pizzeriaapp.viewmodel.UserViewModel
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val userViewModel = UserViewModel()
        val pizzaViewModel = PizzaViewModel()
        val cartViewModel = CartViewModel()

        setContent {
            val navController = rememberNavController()
            LaunchedEffect(Unit) {
                // Cerrar sesión automáticamente al abrir la aplicación
                val auth = Firebase.auth
                auth.signOut()
                // Redirigir siempre a la pantalla de inicio de sesión
                navController.navigate("login") {
                    popUpTo("home") { inclusive = true }
                }
            }
            NavGraph(navController = navController, userViewModel, pizzaViewModel, cartViewModel)
        }
    }
}
