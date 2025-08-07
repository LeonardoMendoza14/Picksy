package com.mendoxy.picksy.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.mendoxy.picksy.presentation.ui.theme.Primary
import com.mendoxy.picksy.presentation.ui.theme.White40

@Composable
fun AlbumCard(
    name: String,
    thumbnailUri: String?,
    nImages: Int = 1,
    size: String = "-",
    onAlbumClick: () -> Unit = {}
){
    Card(modifier = Modifier
        .height(250.dp)
        .padding(8.dp)
        .clickable {
            onAlbumClick()
        },
        colors = CardDefaults.cardColors(containerColor = White40),
        elevation  = CardDefaults.cardElevation(12.dp),
        shape = RoundedCornerShape(0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Box {
                if (thumbnailUri != null) {
                    Image(
                        painter = rememberAsyncImagePainter(model = thumbnailUri),
                        contentDescription = name,
                        modifier = Modifier
                            .height(120.dp)
                            .fillMaxWidth(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .height(120.dp)
                            .fillMaxWidth()
                            .background(color = Color.Gray),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Sin imagen", color = Color.White)
                    }
                }
            }

            Text(
                text = name,
                style = TextStyle(
                    color = Color.Black,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    shadow = Shadow(
                        color = Primary.copy(alpha = 0.4f),
                        offset = Offset(1f, 1f),
                        blurRadius = 2f
                    )
                ),
                modifier = Modifier
                    .padding(top = 12.dp, bottom = 10.dp)
                    .align(Alignment.Start),
                maxLines = 1
            )

            Box(Modifier.fillMaxHeight(), contentAlignment = Alignment.BottomStart) {

                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                    Text(
                        text = "Fotos: ${nImages.toString()}",
                        style = TextStyle(
                            color = Color.Black,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Light
                        ),
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        maxLines = 1
                    )

                    Text(
                        text = size,
                        style = TextStyle(
                            color = Color.Black,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Light
                        ),
                        modifier = Modifier
                            .padding(bottom = 10.dp),
                        maxLines = 1
                    )
                }
            }

        }
    }
}
