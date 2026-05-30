package com.example.imcapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.imcapp.navigation.Rutas

@Composable
fun PantallaIngresoDatos(navController: NavController) {

    // ── Estados para los tres campos (RETO: mutableStateOf con remember) ──
    var nombre by remember { mutableStateOf("") }
    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }

    // Estado para mostrar u ocultar el mensaje de error de validación
    var mostrarError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {

        // ── Título ──
        Text(
            text = "Calculadora de IMC",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Ingresa tus datos para calcular tu\nÍndice de Masa Corporal",
            fontSize = 14.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        // ── Campo: Nombre ──
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            placeholder = { Text("Ej. Juan Pérez") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ── Campo: Peso ──
        OutlinedTextField(
            value = peso,
            onValueChange = {
                peso = it
                mostrarError = false   // ocultar error mientras el usuario escribe
            },
            label = { Text("Peso (kg)") },
            placeholder = { Text("Ej. 70.5") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            isError = mostrarError && !esNumeroValido(peso)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ── Campo: Altura ──
        OutlinedTextField(
            value = altura,
            onValueChange = {
                altura = it
                mostrarError = false
            },
            label = { Text("Altura (m)") },
            placeholder = { Text("Ej. 1.75") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            isError = mostrarError && !esNumeroValido(altura)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // ── [RETO 1] Mensaje de error de validación ──
        if (mostrarError) {
            Text(
                text = "Por favor, ingresa valores válidos",
                color = Color.Red,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ── Botón Calcular ──
        Button(
            onClick = {
                val pesoValido = esNumeroValido(peso)
                val alturaValida = esNumeroValido(altura)

                if (!pesoValido || !alturaValida) {
                    // [RETO 1] Mostrar error si los valores no son válidos
                    mostrarError = true
                } else {
                    // Cálculo del IMC
                    val pesoFloat = peso.toFloat()
                    val alturaFloat = altura.toFloat()
                    val imc = pesoFloat / (alturaFloat * alturaFloat)

                    // Navegar a la Pantalla 2 enviando nombre e IMC
                    val nombreFinal = nombre.ifBlank { "Usuario" }
                    navController.navigate(Rutas.resultadoRuta(nombreFinal, imc))
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = MaterialTheme.shapes.medium
        ) {
            Text(
                text = "Calcular IMC",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

/**
 * Función auxiliar: verifica que el String sea un número mayor a 0.
 */
private fun esNumeroValido(valor: String): Boolean {
    val numero = valor.trim().toFloatOrNull()
    return numero != null && numero > 0f
}
