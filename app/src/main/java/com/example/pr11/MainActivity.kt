package com.example.pr11

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Screen()
        }
    }
}


@Composable
fun Screen() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Text(
            text = "Верх",
            fontSize = 18.sp,
            color = Color.White,
            modifier = Modifier.align(Alignment.TopStart)
                .background(Color.Red)
                .padding(8.dp)
        )

        Text(
            text = "Центр",
            fontSize = 18.sp,
            color = Color.White,
            modifier = Modifier
                .align(Alignment.Center)
                .background(Color.Blue)
                .padding(8.dp)
        )

        Text(
            text = "Низ",
            fontSize = 18.sp,
            color = Color.White,
            modifier = Modifier
                .align(Alignment.BottomEnd).padding(16.dp)
                .background(Color.Magenta)
                .padding(8.dp)
        )
    }
}
