package com.example.temperatureapp

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.temperatureapp.ui.theme.TemperatureAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TemperatureAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ConverterScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@SuppressLint("DefaultLocale")
@Composable
fun ConverterScreen(modifier: Modifier = Modifier) {
    var userInput by remember { mutableStateOf("") }
    var cTemp by remember { mutableDoubleStateOf(0.0) }
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Text(
            text = "Temperature Converter",
            fontSize = 70.sp,
            lineHeight = 70.sp,
            textAlign = TextAlign.Center,
            color = Color(0xff0000ff)

        )
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Enter a temperature in Fahrenheit:",
                fontSize = 30.sp,
                lineHeight = 30.sp,
                textAlign = TextAlign.Center
            )
            TextField(
                value = userInput,
                onValueChange = {userInput = it},
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
            )
        }
        Row(

        ) {
            Text(
                text = "Celsius: ",
                fontSize = 40.sp
            )
            Text(
                text = String.format("%.2f", cTemp),
                fontSize = 40.sp
            )
        }
        Button(
            onClick = {
                cTemp = fahrenheitToCelsius(userInput.toDouble())
            }
        ) {
            Text("Calculate")
        }
    }
}

fun fahrenheitToCelsius(fTemp: Double):Double {
    return (fTemp - 32)*5.0/9.0
}