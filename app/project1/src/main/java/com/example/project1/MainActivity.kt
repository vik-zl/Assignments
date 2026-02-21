package com.example.project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Project1UI()
        }
    }
}

@Composable
fun Project1UI() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // BOX:
        Box(
            modifier = Modifier
                .width(130.dp)
                .height(80.dp)
                .background(Color.Red),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Hello",
                color = Color.White,
                fontSize = 28.sp,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // COLUMN
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Android",
                color = Color.White,
                fontSize = 22.sp,
                modifier = Modifier
                    .background(Color.Red)
                    .padding(horizontal = 14.dp, vertical = 8.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Kotlin",
                color = Color.White,
                fontSize = 22.sp,
                modifier = Modifier
                    .background(Color.Red)
                    .padding(horizontal = 20.dp, vertical = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // ROW
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.12f),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
        }
    }
}