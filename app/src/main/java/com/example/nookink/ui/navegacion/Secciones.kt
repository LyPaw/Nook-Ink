package com.example.nookink.ui.navegacion

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.NavDestination
data class Seccion(
    val ruta: String,
    val titulo: String,
    val icono: ImageVector
)

// Las dos primeras van en la barra inferior
val seccionesMenu = listOf(
    Seccion(Rutas.ESTANTERIA, "Estantería", Icons.Default.Home),
    Seccion(Rutas.FORMULARIO, "Libro", Icons.AutoMirrored.Filled.MenuBook),
    Seccion(Rutas.ACERCA_DE, "Acerca de", Icons.Default.Menu)
)

// ¿El destino actual es esta sección?
fun NavDestination?.esSeccion(seccion: Seccion): Boolean =
    this?.route == seccion.ruta

// Cambia de sección sin acumular pantallas en la pila
fun NavController.irASeccion(ruta: String) {
    navigate(ruta) {
        popUpTo(Rutas.ESTANTERIA) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
