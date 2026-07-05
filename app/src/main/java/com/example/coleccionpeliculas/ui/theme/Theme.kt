package com.example.coleccionpeliculas.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val TemaClaro = lightColorScheme(
    primary = AzulClaro,
    background = FondoClaro,
    surface = TarjetaClaro,
    onPrimary = Color.White,
    onBackground = Color.Black,
    onSurface = Color.Black
)

private val TemaOscuro = darkColorScheme(
    primary = AzulOscuro,
    background = FondoOscuro,
    surface = TarjetaOscuro,
    onPrimary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White
)

@Composable
fun ColeccionPeliculasTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colores = if (darkTheme) {
        TemaOscuro
    } else {
        TemaClaro
    }

    MaterialTheme(
        colorScheme = colores,
        typography = Typography,
        content = content
    )
}