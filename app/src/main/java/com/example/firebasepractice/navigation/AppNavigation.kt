package com.example.firebasepractice.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.firebasepractice.screens.CreateItemScreen
import com.example.firebasepractice.screens.ItemListScreen
import com.example.firebasepractice.viewmodel.ItemViewModel

@Composable
fun AppNavigation(viewModel: ItemViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            ItemListScreen(
                viewModel = viewModel,
                onCreateClick = { navController.navigate("create") }
            )
        }
        composable("create") {
            CreateItemScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
