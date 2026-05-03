package com.gustavo.miproyect1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gustavo.miproyect1.ui.theme.Miproyect1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Miproyect1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ThermostatScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ThermostatScreen(modifier: Modifier = Modifier) {
    var temperature by remember { mutableIntStateOf(20) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        DisplayComponent(temperature = temperature)
        Spacer(modifier = Modifier.height(32.dp))
        ControlComponent(
            onIncrease = { temperature++ },
            onDecrease = { temperature-- }
        )
    }
}

@Composable
fun DisplayComponent(temperature: Int) {
    val isHot = temperature >= 25
    val color = if (isHot) Color.Red else Color.Blue
    val icon = if (isHot) Icons.Filled.WbSunny else Icons.Filled.AcUnit
    val statusText = if (isHot) "Calor" else "Frío"

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = statusText,
            tint = color,
            modifier = Modifier.size(120.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "$temperature°C",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )
        Text(
            text = statusText,
            fontSize = 24.sp,
            color = color
        )
    }
}

@Composable
fun ControlComponent(onIncrease: () -> Unit, onDecrease: () -> Unit) {
    Row(
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxWidth()
    ) {
        Button(
            onClick = onDecrease,
            modifier = Modifier.padding(end = 16.dp)
        ) {
            Text("Bajar")
        }
        Button(
            onClick = onIncrease
        ) {
            Text("Subir")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ThermostatPreview() {
    Miproyect1Theme {
        ThermostatScreen()
    }
}