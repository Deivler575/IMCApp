package com.example.imcapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.imcapp.screens.PantallaIngresoDatos
import com.example.imcapp.screens.PantallaResultado

// Definición de rutas de navegación
object Rutas {
    const val PANTALLA_INGRESO = "ingreso"
    const val PANTALLA_RESULTADO = "resultado/{nombre}/{imc}"

    fun resultadoRuta(nombre: String, imc: Float): String {
        return "resultado/$nombre/$imc"
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Rutas.PANTALLA_INGRESO
    ) {
        // Pantalla 1: Ingreso de datos
        composable(route = Rutas.PANTALLA_INGRESO) {
            PantallaIngresoDatos(navController = navController)
        }

        // Pantalla 2: Resultado — acepta dos parámetros: nombre (String) e imc (Float)
        composable(
            route = Rutas.PANTALLA_RESULTADO,
            arguments = listOf(
                navArgument("nombre") { type = NavType.StringType },
                navArgument("imc") { type = NavType.FloatType }
            )
        ) { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombre") ?: ""
            val imc = backStackEntry.arguments?.getFloat("imc") ?: 0f
            PantallaResultado(
                nombre = nombre,
                imc = imc,
                navController = navController
            )
        }
    }
}
