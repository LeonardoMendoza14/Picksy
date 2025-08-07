package com.mendoxy.picksy.presentation.ui.homeScreen.homeScreenTopBar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.navigation.NavHostController
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.currentBackStackEntryAsState
import com.mendoxy.picksy.presentation.ui.homeScreen.nav.AppHomeScreen
import com.mendoxy.picksy.presentation.ui.theme.Active
import com.mendoxy.picksy.presentation.ui.theme.Bg
import com.mendoxy.picksy.presentation.ui.theme.Primary

@Composable
fun HomeScreenTopbar(homeNavController: NavHostController){
    val route = homeNavController.currentBackStackEntryAsState().value?.destination?.route

    var label by remember { mutableStateOf("") }

    when(route){

        AppHomeScreen.AlbumSelectScreen.route ->{
            label = AppHomeScreen.AlbumSelectScreen.label
        }

        AppHomeScreen.TrashScreen.route ->{
            label = AppHomeScreen.TrashScreen.label
        }

        else -> {
            label = AppHomeScreen.SwipeableScreen.label
        }

    }

    Card(
        //elevation = CardDefaults.cardElevation(8.dp),
        shape = RectangleShape
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(40.dp)
                .background(Bg)
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = "Picksy",
                style = TextStyle(
                    color = Active,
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
                    .align(Alignment.CenterStart),
                maxLines = 1
            )

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    style = TextStyle(
                        color = Active,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        shadow = Shadow(
                            color = Primary.copy(alpha = 0.4f),
                            offset = Offset(1f, 1f),
                            blurRadius = 2f
                        )
                    ),
                    modifier = Modifier
                        .padding(top = 12.dp, bottom = 10.dp),
                    maxLines = 1
                )
            }

        }
    }
}