package com.ghyfari0040.assesmen_mobpro.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.ghyfari0040.assesmen_mobpro.ui.screen.SavingHomeScreen
import com.ghyfari0040.assesmen_mobpro.ui.screen.SavingResultScreen

@Composable
fun SetupNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { SavingHomeScreen(navController) }
        composable("result/{itemName}/{days}") { backStackEntry ->
            val name = backStackEntry.arguments?.getString("itemName") ?: "Barang"
            val days = backStackEntry.arguments?.getString("days") ?: "0"
            SavingResultScreen(navController, name, days)
        }
    }
}