package com.example.module5task4.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.module5task4.presentation.ui.screen.AddTodoScreen
import com.example.module5task4.presentation.ui.screen.TodoListScreen
import com.example.module5task4.presentation.viewmodel.TodoViewModelFactory
import androidx.compose.ui.platform.LocalContext

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val viewModel = viewModel<com.example.module5task4.presentation.viewmodel.TodoViewModel>(
        factory = TodoViewModelFactory(context)
    )

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            TodoListScreen(
                viewModel = viewModel,
                onAddClick = { navController.navigate("add") }
            )
        }
        composable("add") {
            AddTodoScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}