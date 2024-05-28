package com.example.pizzeriaapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.pizzeriaapp.ui.screens.*
import com.example.pizzeriaapp.viewmodel.*

@Composable
fun NavGraph(navController: NavHostController, userViewModel: UserViewModel, pizzaViewModel: PizzaViewModel, cartViewModel: CartViewModel) {
    NavHost(navController = navController, startDestination = "login") {
        composable("login") { LoginScreen(navController, userViewModel) }
        composable("register") { RegisterScreen(navController, userViewModel) }
        composable("home") { PizzaListScreen(navController, pizzaViewModel) }
        composable("cart") { CartScreen(navController, cartViewModel) }
    }
}
