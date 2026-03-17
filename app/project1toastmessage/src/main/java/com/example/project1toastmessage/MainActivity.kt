package com.example.project1toastmessage

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.project1toastmessage.ui.theme.AssignmentSubmissionsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AssignmentSubmissionsTheme {
                ToastExample()
            }
        }
    }
}

@Composable
fun ToastExample(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = {
                Toast.makeText(
                    context,
                    "Hello! This is a toast message.",
                    Toast.LENGTH_LONG
                ).show()
            }
        ) {
            Text(text = "Show Toast")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ToastExamplePreview() {
    AssignmentSubmissionsTheme {
        ToastExample()
    }
}