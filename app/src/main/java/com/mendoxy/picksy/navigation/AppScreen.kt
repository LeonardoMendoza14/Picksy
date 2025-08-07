package com.mendoxy.picksy.navigation

import androidx.compose.ui.graphics.vector.ImageVector

sealed class AppScreen(val route: String) {
    object HomeScreen: AppScreen("homeScreen")
}