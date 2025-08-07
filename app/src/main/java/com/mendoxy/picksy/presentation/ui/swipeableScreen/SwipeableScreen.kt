package com.mendoxy.picksy.presentation.ui.swipeableScreen

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.mendoxy.picksy.domain.permissionHandler.hasGalleryPermission
import com.mendoxy.picksy.domain.permissionHandler.isPermissionPermanentlyDenied
import com.mendoxy.picksy.domain.permissionHandler.rememberGalleryPermissionLauncher
import com.mendoxy.picksy.presentation.components.SwipeableCard
import com.mendoxy.picksy.presentation.ui.swipeableScreen.swipeableScreenViewModel.SwipeableScreenViewModel
import com.mendoxy.picksy.presentation.ui.theme.Active
import com.mendoxy.picksy.presentation.ui.theme.White80

@Composable
fun SwipeableScreen(
    albumId: String,
    albumName: String,
    homeNavController: NavHostController,
    viewModel: SwipeableScreenViewModel = hiltViewModel()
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

    if (hasPermission) {

        val photos by viewModel.photos.collectAsState()
        val currentIndex by viewModel.currentIndex.collectAsState()

        val visibleCards = photos.drop(currentIndex).take(2)

        LaunchedEffect(albumId){
            if(albumId.isNotEmpty()) {
                viewModel.resetPhotoIndex()
                viewModel.getAllPhotos(albumId = Uri.decode(albumId))
            }
        }

        visibleCards.reversed().forEachIndexed { i, photo ->
            SwipeableCard(
                imageUri = photo,
                onAccepted = {
                    viewModel.nextPhoto()
                },
                onRejected = {
                    viewModel.nextPhoto()
                }
            )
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
                        "Necesitamos permisos para poder mostrar las fotos " +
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