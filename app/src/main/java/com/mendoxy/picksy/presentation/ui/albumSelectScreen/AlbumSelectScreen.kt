package com.mendoxy.picksy.presentation.ui.albumSelectScreen

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateValueAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.mendoxy.picksy.domain.model.AlbumModel
import com.mendoxy.picksy.domain.permissionHandler.hasGalleryPermission
import com.mendoxy.picksy.domain.permissionHandler.isPermissionPermanentlyDenied
import com.mendoxy.picksy.domain.permissionHandler.rememberGalleryPermissionLauncher
import com.mendoxy.picksy.presentation.components.AlbumCard
import com.mendoxy.picksy.presentation.ui.albumSelectScreen.albumSelectViewModel.AlbumSelectScreenViewModel
import com.mendoxy.picksy.presentation.ui.homeScreen.nav.AppHomeScreen
import com.mendoxy.picksy.presentation.ui.theme.Active
import com.mendoxy.picksy.presentation.ui.theme.White80

@Composable
fun AlbumSelectScreen(
    homeNavController: NavHostController,
    viewModel: AlbumSelectScreenViewModel = hiltViewModel()
    ){
    val context = LocalContext.current
    val activity = context as? Activity
    var hasPermission by remember { mutableStateOf(hasGalleryPermission(context)) }
    var permanentlyDenied by remember { mutableStateOf(false) }

    val permission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        Manifest.permission.READ_MEDIA_IMAGES
    } else {
        Manifest.permission.READ_EXTERNAL_STORAGE
    }

    val launchPermissionRequest = rememberGalleryPermissionLauncher { granted ->
        hasPermission = granted
        if (!granted && activity != null) {
            permanentlyDenied = isPermissionPermanentlyDenied(activity, permission)
        }
    }

    val albums by viewModel.albums

    if (hasPermission) {

        LaunchedEffect(Unit) {
            if (hasPermission) {
                viewModel.getAlbums()
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(8.dp)
        ) {
            items(albums.size){index ->
                val currentAlbum = albums[index]
                AlbumCard(
                    name = currentAlbum.name,
                    thumbnailUri = currentAlbum.thumbnailUri?.toString(),
                    nImages = currentAlbum.photoCount,
                    size = viewModel.convertSize(currentAlbum.totalSizeBytes),
                    onAlbumClick = {
                        homeNavController.navigate(AppHomeScreen.SwipeableScreenWithArgs.createRoute(albumId = currentAlbum.id, albumName = currentAlbum.name)){
                            popUpTo(AppHomeScreen.AlbumSelectScreen.route){
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )

            }
        }
        
    } else {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(30.dp),
                elevation = CardDefaults.cardElevation(12.dp),
                colors = CardDefaults.cardColors(containerColor = White80)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        "Necesitamos permisos para poder mostrar los albums " +
                                "en ningun momento recabamos o sale de tu telefono ninguna foto",
                        Modifier.padding(bottom = 8.dp)
                    )
                    Button(
                        onClick = {
                            if (permanentlyDenied && activity != null) {
                                val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                                    data = Uri.fromParts("package", context.packageName, null)
                                }
                                context.startActivity(intent)
                            } else {
                                launchPermissionRequest()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Active)
                    ) {
                        Text(if (permanentlyDenied) "Ir a ajustes" else "Conceder permiso")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PrevAlbumSelectScreen(){
    AlbumSelectScreen(rememberNavController())

}