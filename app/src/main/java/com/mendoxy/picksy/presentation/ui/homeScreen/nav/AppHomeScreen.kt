package com.mendoxy.picksy.presentation.ui.homeScreen.nav

import android.net.Uri
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.ui.graphics.vector.ImageVector

sealed class AppHomeScreen(val route: String, val label: String, val icon: ImageVector){
    object AlbumSelectScreen: AppHomeScreen(route = "albumSelectScreen", label = "Albums", icon = Icons.Default.Home)

    object SwipeableScreenWithArgs : AppHomeScreen(
        route = "swipeableScreen/{albumId}/{albumName}",
        label = "Swipeable",
        icon = Icons.Default.ThumbUp
    ) {
        fun createRoute(albumId: String = "", albumName: String = ""): String =
            "swipeableScreen/${Uri.encode(albumId)}/${Uri.encode(albumName)}"
    }

    object SwipeableScreen: AppHomeScreen("swipeableScreen", "Pick", Icons.Default.ThumbUp)

    object TrashScreen: AppHomeScreen("trashScreen", "Trash", Icons.Default.Delete)
}