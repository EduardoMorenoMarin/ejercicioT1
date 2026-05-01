package com.example.practicaapp

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.practicaapp.constants.Routes
import com.example.practicaapp.screens.home.HomeView
import com.example.practicaapp.screens.vender.VenderScreen


@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Routes.VENDER
    ) {
        composable(Routes.VENDER) {
            VenderScreen(
                onNavigateToHome = { navController.navigate(Routes.HOME) }
            )
        }
        composable(Routes.HOME) {
            HomeView()
        }
    }
}