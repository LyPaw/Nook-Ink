package com.example.nookink.ui.navegacion

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.NavDestination

data class Seccion(
    val ruta: String,
    val titulo: String,
    val icono: ImageVector
)

val seccionesMenu = listOf(
    Seccion(Rutas.ESTANTERIA, "Estantería", Icons.Default.Home),
    Seccion(Rutas.FORMULARIO, "Libro", Icons.AutoMirrored.Filled.MenuBook),
    Seccion(Rutas.PERFIL, "Usuario", Icons.Default.Person),
    Seccion(Rutas.ACERCA_DE, "Acerca de", Icons.Default.Menu)
)

fun NavDestination?.esSeccion(seccion: Seccion): Boolean =
    this?.route == seccion.ruta

fun NavController.irASeccion(ruta: String) {
    navigate(ruta) {
        popUpTo(Rutas.ESTANTERIA)
        launchSingleTop = true
    }
}
