package com.mendoxy.picksy.presentation.components

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter

@Composable
fun SwipeableCard(
    imageUri: Uri,
    onAccepted: () -> Unit,
    onRejected: () -> Unit
) {
    val swipeThreshold = 150.dp
    val swipeThresholdPx = with(LocalDensity.current) { swipeThreshold.toPx() }

    var offsetX by remember { mutableStateOf(0f) }
    val currentOnAccepted by rememberUpdatedState(onAccepted)
    val currentOnRejected by rememberUpdatedState(onRejected)
    val swipeProgress = (offsetX / swipeThresholdPx).coerceIn(-1f, 1f)

    Box(modifier = Modifier.fillMaxSize()) {
        // Fondo rojo (izquierda)
        if (swipeProgress < 0) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(0.5f)
                    .align(Alignment.CenterStart)
                    .background(
                        brush = Brush.horizontalGradient(
                            listOf(
                                Color.Red.copy(alpha = 0.3f * -swipeProgress),
                                Color.Transparent
                            )
                        )
                    )
            )
        }

        // Fondo verde (derecha)
        if (swipeProgress > 0) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(0.5f)
                    .align(Alignment.CenterEnd)
                    .background(
                        brush = Brush.horizontalGradient(
                            listOf(
                                Color.Transparent,
                                Color.Green.copy(alpha = 0.3f * swipeProgress)
                            )
                        )
                    )
            )
        }

        // Tarjeta
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Card(
                modifier = Modifier
                    .size(300.dp, 400.dp)
                    .graphicsLayer {
                        rotationZ = offsetX / 20f
                        transformOrigin = TransformOrigin(0.5f, 1f)
                        translationX = offsetX
                    }
                    .pointerInput(Unit) {
                        detectDragGestures(
                            onDragEnd = {
                                when {
                                    offsetX > swipeThresholdPx -> currentOnAccepted()
                                    offsetX < -swipeThresholdPx -> currentOnRejected()
                                }
                                offsetX = 0f
                            }
                        ) { change, dragAmount ->
                            change.consume()
                            offsetX += dragAmount.x
                        }
                    },
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Image(
                    painter = rememberAsyncImagePainter(model = imageUri),
                    contentDescription = "Imagen de galería",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}
