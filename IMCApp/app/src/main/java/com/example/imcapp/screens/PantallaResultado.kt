package com.example.imcapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// ── Colores para cada categoría (RETO 3) ──
private val ColorBajoPeso   = Color(0xFFE53935) // Rojo
private val ColorNormal     = Color(0xFF43A047) // Verde
private val ColorSobrepeso  = Color(0xFFFF6F00) // Naranja
private val ColorObesidad   = Color(0xFFE53935) // Rojo

/**
 * Datos de clasificación que agrupa: etiqueta, color y descripción.
 */
data class CategoriaIMC(
    val etiqueta: String,
    val color: Color,
    val descripcion: String
)

/**
 * Clasifica el IMC usando when y devuelve la categoría con su color.
 */
fun clasificarIMC(imc: Float): CategoriaIMC {
    return when {
        imc < 18.5f -> CategoriaIMC(
            etiqueta = "Bajo peso",
            color = ColorBajoPeso,
            descripcion = "Tu peso está por debajo del rango saludable. Consulta a un médico."
        )
        imc < 25.0f -> CategoriaIMC(
            etiqueta = "Peso normal",
            color = ColorNormal,
            descripcion = "¡Excelente! Tu peso se encuentra dentro del rango saludable."
        )
        imc < 30.0f -> CategoriaIMC(
            etiqueta = "Sobrepeso",
            color = ColorSobrepeso,
            descripcion = "Tu peso está ligeramente elevado. Considera mejorar tus hábitos."
        )
        else -> CategoriaIMC(
            etiqueta = "Obesidad",
            color = ColorObesidad,
            descripcion = "Tu IMC indica obesidad. Se recomienda consultar a un especialista."
        )
    }
}

@Composable
fun PantallaResultado(
    nombre: String,
    imc: Float,
    navController: NavController
) {
    val categoria = clasificarIMC(imc)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // ── Saludo personalizado ──
        Text(
            text = "Hola $nombre, tu resultado es:",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(32.dp))

        // ── Tarjeta con el resultado ──
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp)),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Tu IMC",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(8.dp))

                // IMC con un decimal
                Text(
                    text = "%.1f".format(imc),
                    fontSize = 56.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = categoria.color
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Barra decorativa con el color de la categoría
                Box(
                    modifier = Modifier
                        .width(80.dp)
                        .height(4.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(categoria.color)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // [RETO 3] Categoría con color dinámico
                Text(
                    text = categoria.etiqueta,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = categoria.color,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = categoria.descripcion,
                    fontSize = 13.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center,
                    lineHeight = 20.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Tabla de referencia rápida
        RangosIMC()

        Spacer(modifier = Modifier.height(32.dp))

        // ── Botón Volver (popBackStack) ──
        OutlinedButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = MaterialTheme.shapes.medium
        ) {
            Text(
                text = "← Volver a ingresar datos",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun RangosIMC() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Tabla de referencia",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(8.dp))
            FilaRango("< 18.5",       "Bajo peso",    ColorBajoPeso)
            FilaRango("18.5 – 24.9",  "Peso normal",  ColorNormal)
            FilaRango("25.0 – 29.9",  "Sobrepeso",    ColorSobrepeso)
            FilaRango("≥ 30.0",       "Obesidad",     ColorObesidad)
        }
    }
}

@Composable
private fun FilaRango(rango: String, etiqueta: String, color: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = rango, fontSize = 12.sp, color = Color.DarkGray)
        Text(
            text = etiqueta,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = color
        )
    }
}
