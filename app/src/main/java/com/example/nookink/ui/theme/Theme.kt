package com.example.nookink.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = ColorTablaDeMaderaOscuro,
    onPrimary = Color(0xFF2A2622),
    primaryContainer = ColorFondoTarjetaBaldaOscuro,
    onPrimaryContainer = Color(0xFFF5EFE6),
    secondary =  Color(0xFFD8B48C),
    onSecondary = Color(0xFF2A2622),
    background = ColorFondoPantallaOscuro,
    onBackground = Color(0xFFF5EFE6),
    surface = ColorFondoTarjetaBaldaOscuro,
    onSurface = Color(0xFFF5EFE6),
    surfaceVariant = Color(0xFF3A342E),
    onSurfaceVariant = Color(0xFFD8CFC2),
    outline = ColorBordeLibroOscuro,
    error = Color(0xFFFFB4AB)
)

private val LightColorScheme = lightColorScheme(
    primary = ColorTablaDeMadera,
    onPrimary = Color(0xFF2A2622),
    primaryContainer = ColorFondoTarjetaBalda,
    onPrimaryContainer = Color(0xFF2A2622),
    secondary = Color(0xFF6B4423),
    onSecondary = Color.White,
    background = ColorFondoPantalla,
    onBackground = Color(0xFF1A1A1A),
    surface = ColorFondoTarjetaBalda,
    onSurface = Color(0xFF1A1A1A),
    surfaceVariant = ColorFondoPantalla,
    onSurfaceVariant = Color(0xFF3A3A3A),
    outline = ColorBordeLibro,
    error = Color(0xFFB3261E)
)

//Este metodo lo he cambiado entero, si tiene lo de dynamicColor coge el color del sistema y solo
//se ponia o blanco o negro, poniendolo como lo tengo abajo si coge los colores que tu quieras,
//esto lo he buscado porque no sabia como se ponia, tampoco tenemos que saberlo.
@Composable
fun AppBibliotecaTheme(
    modoOscuro: Boolean = isSystemInDarkTheme(),
    contenido: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (modoOscuro) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = contenido
    )
}
