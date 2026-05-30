# Calculadora de IMC - Jetpack Compose

App Android de Índice de Masa Corporal con navegación multipantalla.

## Estructura del proyecto

```
app/src/main/java/com/example/imcapp/
├── MainActivity.kt                  ← Entry point
├── navigation/
│   └── AppNavigation.kt             ← NavHost + rutas
├── screens/
│   ├── PantallaIngresoDatos.kt      ← Pantalla 1: formulario + validación
│   └── PantallaResultado.kt         ← Pantalla 2: resultado + colores dinámicos
└── ui/theme/
    └── Theme.kt                     ← Material3 theme
```

## Retos implementados

| Reto | Descripción | Archivo |
|------|-------------|---------|
| RETO 1 | Validación: el botón solo navega si peso y altura son números > 0. Si no, muestra texto rojo. | `PantallaIngresoDatos.kt` |
| RETO 2 | Ruta con dos parámetros: `resultado/{nombre}/{imc}` usando `navArgument` | `AppNavigation.kt` |
| RETO 3 | Color dinámico según categoría: Verde / Naranja / Rojo | `PantallaResultado.kt` |

## Cómo funciona la navegación con parámetros (RETO 2)

La ruta se define así en `AppNavigation.kt`:
```kotlin
composable(
    route = "resultado/{nombre}/{imc}",
    arguments = listOf(
        navArgument("nombre") { type = NavType.StringType },
        navArgument("imc")    { type = NavType.FloatType }
    )
)
```
Y se navega pasando los valores directamente en la URL:
```kotlin
navController.navigate("resultado/$nombreFinal/$imc")
```

## Guía de commits sugeridos para GitHub

```bash
git init
git add .
git commit -m "Estructura inicial del proyecto y configuración de Gradle"

# Agrega PantallaIngresoDatos.kt y Theme.kt
git commit -m "Pantalla 1: UI con Column, TextField y Spacer"

# Agrega validación (mostrarError, esNumeroValido)
git commit -m "Lógica de estados y validación en Pantalla 1 - RETO 1"

# Agrega AppNavigation.kt con ruta de dos parámetros
git commit -m "Configuración de NavHost y rutas con múltiples parámetros - RETO 2"

# Agrega PantallaResultado.kt completa
git commit -m "Pantalla 2: saludo personalizado, clasificación when y popBackStack"

# Agrega colores dinámicos y tabla de referencia
git commit -m "Retos visuales completados: colores dinámicos por categoría - RETO 3"
```

## Clasificación IMC

| IMC | Categoría | Color |
|-----|-----------|-------|
| < 18.5 | Bajo peso | 🔴 Rojo |
| 18.5 – 24.9 | Peso normal | 🟢 Verde |
| 25.0 – 29.9 | Sobrepeso | 🟠 Naranja |
| ≥ 30.0 | Obesidad | 🔴 Rojo |
