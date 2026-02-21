package com.example.project3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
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
        setContent { Project3UI() }
    }
}

@Composable
fun Project3UI(modifier: Modifier = Modifier) {
    val resultText = remember { mutableStateOf("What is your gender?") }
    val maleChecked = remember { mutableStateOf(false) }
    val femaleChecked = remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF027CDD)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(150.dp))

        Text(
            text = resultText.value,
            fontSize = 24.sp,
            color = Color.White,
            modifier = Modifier
                .width(300.dp)
                .background(Color(0xFFAABBCC))
                .padding(vertical = 15.dp),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(50.dp))

        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = maleChecked.value,
                    onCheckedChange = {
                        maleChecked.value = it
                        femaleChecked.value = false
                        resultText.value = if (it) "Your gender is Male" else "What is your gender?"
                    },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color.Green,
                        uncheckedColor = Color.White
                    )
                )
                Text(text = "Male", fontSize = 20.sp, color = Color.White)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = femaleChecked.value,
                    onCheckedChange = {
                        femaleChecked.value = it
                        maleChecked.value = false
                        resultText.value = if (it) "Your gender is Female" else "What is your gender?"
                    },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color.Green,
                        uncheckedColor = Color.White
                    )
                )
                Text(text = "Female", fontSize = 20.sp, color = Color.White)
            }
        }
    }
}