package com.example.nookink.model

import androidx.compose.ui.graphics.Color

data class Libro(
    val id: String,
    val titulo: String,
    val tituloLomo: String,
    val descripcion: String,
    val colorLomo: Color,            // Ahora es un Color directamente (antes era un texto "#8E3B2F").
    val valoracion: Double,
    val tieneImagen: Boolean = false,
    val imagen: String = "",
    val mostradoEnEstanteria: Boolean = true,
    val altoEnDp: Int = 110,
    val esPropio: Boolean = false          // nuevo: 1984 y El principito son propios; los otros 14 son de prueba
)