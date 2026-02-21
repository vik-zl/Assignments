package com.example.project2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { Project2UI() }
    }
}

@Composable
fun Project2UI(modifier: Modifier = Modifier) {
    val isMagicDone = remember { mutableStateOf(false) }
    val buttonColor = remember { mutableStateOf(Color.Red) }
    val buttonText = remember { mutableStateOf("Do Your Magic") }
    val buttonTextColor = remember { mutableStateOf(Color.White) }
    val showHelloCompose = remember { mutableStateOf(false) }

    val textFieldValue = remember { mutableStateOf("") }
    val shownUserText = remember { mutableStateOf("") }

    val imageRes = remember { mutableStateOf(R.drawable.first_image) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = imageRes.value),
            contentDescription = "My Image",
            modifier = Modifier.size(250.dp),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (showHelloCompose.value) {
            Text(
                text = "Hello Compose",
                color = Color.Black,
                fontSize = 22.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        Button(
            onClick = {
                if (!isMagicDone.value) {
                    shownUserText.value = textFieldValue.value

                    buttonColor.value = Color.Green
                    buttonText.value = "Magic Done"
                    buttonTextColor.value = Color.Black

                    showHelloCompose.value = true
                    imageRes.value = R.drawable.second_image
                    isMagicDone.value = true
                } else {
                    buttonColor.value = Color.Red
                    buttonText.value = "Do Your Magic"
                    buttonTextColor.value = Color.White

                    showHelloCompose.value = false
                    imageRes.value = R.drawable.first_image

                    shownUserText.value = ""
                    textFieldValue.value = ""

                    isMagicDone.value = false
                }
            },
            modifier = Modifier.size(250.dp, 60.dp),
            colors = ButtonDefaults.buttonColors(containerColor = buttonColor.value),
            border = BorderStroke(2.dp, Color.Black)
        ) {
            Text(
                text = buttonText.value,
                color = buttonTextColor.value,
                fontSize = 20.sp,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = textFieldValue.value,
            onValueChange = { textFieldValue.value = it },
            label = { Text(text = "Enter a number") },
            modifier = Modifier.width(300.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            visualTransformation = PasswordVisualTransformation(),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )

        if (shownUserText.value.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = shownUserText.value,
                color = Color.Red,
                fontSize = 22.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}