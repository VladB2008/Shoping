package com.example.shoping.Screen.screen

import android.graphics.drawable.Icon
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import com.example.shoping.ui.theme.Card1

@Composable
fun ImageCard(text: String, price:Int, icon: Painter,modifier: Modifier) {
    Card(){
        Text(text,color= Color.White)
        Text("$price ₽")
        Image(
            painter = icon,
            contentDescription = "COVID"
        )
    }
}

@Composable
fun Card(modifier: Modifier = Modifier) {
    
}

