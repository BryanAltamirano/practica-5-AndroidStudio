package com.example.practica5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PantallaCalculadora()
        }
    }
}

@Composable
fun PantallaCalculadora() {

    // Estados
    var num1 by remember { mutableStateOf("") }
    var num2 by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("0") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Calculadora Básica",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Campo 1
        OutlinedTextField(
            value = num1,
            onValueChange = { num1 = it },
            label = { Text("Primer número") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Campo 2
        OutlinedTextField(
            value = num2,
            onValueChange = { num2 = it },
            label = { Text("Segundo número") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(15.dp))

        // Botón sumar
        Button(
            onClick = {
                val n1 = num1.toDoubleOrNull() ?: 0.0
                val n2 = num2.toDoubleOrNull() ?: 0.0

                resultado = (n1 + n2).toString()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Sumar")
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Resultado
        Text(
            text = "Resultado: $resultado",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(15.dp))

        // Botón limpiar
        Button(
            onClick = {
                num1 = ""
                num2 = ""
                resultado = "0"
            }
        ) {
            Text("Limpiar")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewCalculadora() {
    PantallaCalculadora()
}