package com.mendoxy.picksy.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.mendoxy.picksy.presentation.ui.homeScreen.HomeScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = AppScreen.HomeScreen.route
    ){
        composable(AppScreen.HomeScreen.route){
            HomeScreen(navController)
        }

    }
}