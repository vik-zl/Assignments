package com.example.project4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { Project4UI() }
    }
}

@Composable
fun Project4UI(modifier: Modifier = Modifier) {
    val backgroundColor = remember { mutableStateOf(Color.White) }
    val selectedOptionIndex = remember { mutableStateOf(0) }

    val colorOptions = listOf("Red", "Green", "Yellow", "Gray")
    val colorValues = listOf(Color.Red, Color.Green, Color.Yellow, Color.Gray)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor.value),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(50.dp))

        Text(
            text = "Select a Color:",
            fontSize = 24.sp,
            color = Color.Black,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))

        Column {
            colorOptions.forEachIndexed { index, colorName ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = index == selectedOptionIndex.value,
                        onClick = { selectedOptionIndex.value = index }
                    )
                    Text(text = colorName, fontSize = 20.sp, color = Color.Black)
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(onClick = { backgroundColor.value = colorValues[selectedOptionIndex.value] }) {
            Text(text = "Change Background Color")
        }
    }
}