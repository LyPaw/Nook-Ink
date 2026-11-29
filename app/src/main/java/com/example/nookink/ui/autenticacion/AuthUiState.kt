package com.example.nookink.ui.autenticacion

import com.example.nookink.model.UsuarioAuth

data class AuthUiState(
    val usuario: UsuarioAuth? = null,
    val esInvitado: Boolean = false,
    val cargando: Boolean = false,
    val mensaje: String? = null,
    val error: String? = null,
    val sesionIniciada: Boolean = false,
    val sesionCerrada: Boolean = false
)
