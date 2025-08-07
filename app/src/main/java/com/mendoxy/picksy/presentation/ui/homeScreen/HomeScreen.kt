package com.mendoxy.picksy.presentation.ui.homeScreen


import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mendoxy.picksy.presentation.ui.homeScreen.homeScreenContent.HomeScreenContent
import com.mendoxy.picksy.presentation.ui.homeScreen.homeScreenTopBar.HomeScreenTopbar
import com.mendoxy.picksy.presentation.ui.homeScreen.homeSreenBottomBar.HomeScreenBottomBar
import com.mendoxy.picksy.presentation.ui.theme.Bg

/**
 * Vista principal manejada por AppNavigation
 *
 * @param content Contenido de la vista, un InnerNavHost para controlar la vista de cada screen
 * @param bottomBar Barra de navegación inferior que controla la vista enviada al InnerNavHost
 */

@Composable
fun HomeScreen(navController: NavHostController){
    val homeNavController = rememberNavController()

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
        containerColor = Bg,
        topBar = {
            HomeScreenTopbar(homeNavController)
        },
        content = {
            HomeScreenContent(it, homeNavController)
        },
        bottomBar = {
            HomeScreenBottomBar(homeNavController)
        }
    )
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview(){
    HomeScreen(rememberNavController())
}