package com.mendoxy.picksy.presentation.ui.homeScreen.homeSreenBottomBar

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.mendoxy.picksy.presentation.ui.homeScreen.nav.AppHomeScreen
import com.mendoxy.picksy.presentation.ui.theme.Active
import com.mendoxy.picksy.presentation.ui.theme.Inactive
import com.mendoxy.picksy.presentation.ui.theme.White40

@Composable
fun HomeScreenBottomBar(homeNavController: NavHostController) {
    val currentScreen = homeNavController.currentBackStackEntryAsState().value?.destination?.route

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp)
            .height(76.dp)
            .navigationBarsPadding(),
        shape = RoundedCornerShape(50),
        elevation = CardDefaults.cardElevation(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = White40
        )
    ) {
        NavigationBar(
            modifier = Modifier.fillMaxSize(),
            containerColor = White40
        ) {
            listOf(
                AppHomeScreen.AlbumSelectScreen,
                AppHomeScreen.SwipeableScreen,
                AppHomeScreen.TrashScreen
            ).forEach { screen ->
                val selected = when (screen) {
                    AppHomeScreen.SwipeableScreen -> currentScreen?.startsWith("swipeableScreen") == true
                    else -> screen.route == currentScreen
                }

                val scale = animateFloatAsState(
                    targetValue = if (selected) 1.2f else 1.0f,
                    label = "scale"
                )

                val labelColor by animateColorAsState(
                    targetValue = if (selected) Active else Inactive,
                    label = "labelColor"
                )

                NavigationBarItem(
                    selected = selected,
                    onClick = {
                        if(!selected) {
                            homeNavController.navigate(screen.route) {
                                popUpTo(homeNavController.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                    icon = {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = screen.icon,
                                contentDescription = null,
                                tint = if (selected) Active else Inactive,
                                modifier = Modifier
                                    .size(24.dp)
                                    .graphicsLayer {
                                        scaleX = scale.value
                                        scaleY = scale.value
                                    }
                            )

                            this@NavigationBar.AnimatedVisibility(
                                visible = selected,
                                enter = fadeIn() + slideInVertically(initialOffsetY = { it / 2 }),
                                exit = fadeOut() + slideOutVertically(targetOffsetY = { it / 2 })
                            ) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.BottomCenter)
                                        .padding(top = 30.dp)
                                        .width(6.dp)
                                        .height(6.dp)
                                        .background(Active, shape = RoundedCornerShape(50))
                                )
                            }
                        }
                    },
                    label = {
                        Text(
                            text = screen.label,
                            color = labelColor
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = Color.Transparent
                    )
                )
            }
        }
    }
}