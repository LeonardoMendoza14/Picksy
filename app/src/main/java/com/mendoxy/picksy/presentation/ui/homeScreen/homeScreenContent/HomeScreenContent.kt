package com.mendoxy.picksy.presentation.ui.homeScreen.homeScreenContent

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.mendoxy.picksy.presentation.ui.albumSelectScreen.AlbumSelectScreen
import com.mendoxy.picksy.presentation.ui.homeScreen.nav.AppHomeScreen
import com.mendoxy.picksy.presentation.ui.swipeableScreen.SwipeableScreen
import com.mendoxy.picksy.presentation.ui.trashScreen.TrashScreen

@Composable
fun HomeScreenContent(paddingValues : PaddingValues, homeNavController: NavHostController){
    Box(modifier = Modifier
        .padding(paddingValues)
        .fillMaxSize()
    ){
        NavHost(
            navController = homeNavController,
            startDestination = AppHomeScreen.AlbumSelectScreen.route
        ){
            composable(AppHomeScreen.AlbumSelectScreen.route){
                AlbumSelectScreen(homeNavController)
            }

            composable(route = AppHomeScreen.SwipeableScreenWithArgs.route,
                arguments = listOf(
                    navArgument("albumId"){ type = NavType.StringType },
                    navArgument("albumName"){ type = NavType.StringType }
                    )
                ){ backStack ->
                val albumId = backStack.arguments?.getString("albumId") ?: ""
                val albumName = backStack.arguments?.getString("albumName") ?: ""

                SwipeableScreen(albumId = albumId, albumName = albumName, homeNavController)

            }

            composable(route = AppHomeScreen.SwipeableScreen.route){
                SwipeableScreen(albumId = "", albumName = "", homeNavController)
            }

            composable(AppHomeScreen.TrashScreen.route){
                TrashScreen(homeNavController = homeNavController)
            }
        }
    }
}