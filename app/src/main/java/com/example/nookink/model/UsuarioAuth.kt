package com.example.nookink.model

// Datos del usuario que muestra la cabecera del menú lateral.
data class UsuarioAuth(
    val nombre: String?,
    val email: String,
    val fotoUrl: String? = null
)