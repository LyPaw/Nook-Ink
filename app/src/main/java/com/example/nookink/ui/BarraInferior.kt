package com.example.nookink.ui

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavDestination
import com.example.nookink.ui.navegacion.Rutas
import com.example.nookink.ui.navegacion.Seccion
import com.example.nookink.ui.navegacion.esSeccion
import com.example.nookink.ui.navegacion.seccionesMenu

val seccionesBarra = seccionesMenu.take(3)   // Estantería, Libro y Usuario

@Composable
fun BarraInferior(
    destino: NavDestination?,
    onSeccionClick: (Seccion) -> Unit
) {
    NavigationBar {
        seccionesBarra.forEach { seccion ->
            NavigationBarItem(
                selected = destino.esSeccion(seccion) ||
                        (seccion.ruta == Rutas.ESTANTERIA && destino?.route == Rutas.DETALLE),
                onClick = { onSeccionClick(seccion) },
                icon = { Icon(seccion.icono, contentDescription = null) },
                label = { Text(seccion.titulo) }
            )
        }
    }
}
