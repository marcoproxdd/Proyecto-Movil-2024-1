package com.example.pizzeriaapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pizzeriaapp.ui.screens.*
import com.example.pizzeriaapp.viewmodel.*

@Composable
fun NavGraph(
    navController: NavHostController,
    userViewModel: UserViewModel,
    cartViewModel: CartViewModel,
    pizzaViewModel: PizzaViewModel,
    beverageViewModel: BeverageViewModel,
    orderViewModel: OrderViewModel,
    startDestination: String = "home"
) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable("home") { HomeScreen(navController) }
        composable("login") { LoginScreen(navController, userViewModel) }
        composable("register") { RegisterScreen(navController, userViewModel) }
        composable("cart") { CartScreen(navController, cartViewModel) }
        composable("pizzaList") { PizzaSelectionScreen(navController, pizzaViewModel) }
        composable("beverages") { BeverageSelectionScreen(navController, beverageViewModel) }
        // Añade más rutas según sea necesario
    }
}
