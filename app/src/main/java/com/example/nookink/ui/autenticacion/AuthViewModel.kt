package com.example.nookink.ui.autenticacion

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nookink.data.AuthRepository
import com.example.nookink.model.UsuarioAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    var uiState by mutableStateOf(AuthUiState())
        private set

    init {
        uiState = uiState.copy(usuario = AuthRepository.usuarioActual())
    }

    fun iniciarSesion(email: String, clave: String) {
        viewModelScope.launch {
            uiState = uiState.copy(cargando = true, error = null)
            try {
                AuthRepository.iniciarSesion(email, clave)
                uiState = uiState.copy(
                    cargando = false,
                    usuario = AuthRepository.usuarioActual(),
                    sesionIniciada = true
                )
            } catch (e: Exception) {
                uiState = uiState.copy(cargando = false, error = mensajeError(e))
            }
        }
    }

    fun entrarConGoogle(context: Context) {
        viewModelScope.launch {
            uiState = uiState.copy(cargando = true, error = null)
            try {
                val token = AuthRepository.obtenerIdTokenGoogle(context)
                AuthRepository.iniciarConGoogle(token)
                uiState = uiState.copy(
                    cargando = false,
                    usuario = AuthRepository.usuarioActual(),
                    sesionIniciada = true
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    cargando = false,
                    error = when {
                        e.message?.contains("cancel", ignoreCase = true) == true ->
                            "Acceso con Google cancelado."
                        else -> "No se pudo completar el acceso con Google."
                    }
                )
            }
        }
    }

    fun iniciarConGoogle(idToken: String) {
        viewModelScope.launch {
            uiState = uiState.copy(cargando = true, error = null)
            try {
                AuthRepository.iniciarConGoogle(idToken)
                uiState = uiState.copy(
                    cargando = false,
                    usuario = AuthRepository.usuarioActual(),
                    sesionIniciada = true
                )
            } catch (e: Exception) {
                uiState = uiState.copy(cargando = false, error = mensajeError(e))
            }
        }
    }

    fun mostrarError(mensaje: String) {
        uiState = uiState.copy(cargando = false, error = mensaje)
    }

    fun entrarComoInvitado() {
        uiState = uiState.copy(
            usuario = UsuarioAuth(nombre = "Invitado", email = ""),
            esInvitado = true,
            sesionIniciada = true
        )
    }


    fun registrar(nombre: String, email: String, clave: String) {
        viewModelScope.launch {
            uiState = uiState.copy(cargando = true, error = null)
            try {
                AuthRepository.registrar(nombre, email, clave)
                uiState = uiState.copy(
                    cargando = false,
                    usuario = AuthRepository.usuarioActual(),
                    sesionIniciada = true
                )
            } catch (e: Exception) {
                uiState = uiState.copy(cargando = false, error = mensajeError(e))
            }
        }
    }

    fun recuperarClave(email: String) {
        viewModelScope.launch {
            uiState = uiState.copy(cargando = true, error = null)
            try {
                AuthRepository.recuperarClave(email)
                uiState = uiState.copy(
                    cargando = false,
                    mensaje = "Si el correo existe, recibirás un enlace para cambiar la contraseña."
                )
            } catch (e: Exception) {
                uiState = uiState.copy(cargando = false, error = mensajeError(e))
            }
        }
    }

    fun cerrarSesion() {
        AuthRepository.cerrarSesion()
        uiState = uiState.copy(
            usuario = null,
            esInvitado = false,
            sesionCerrada = true
        )
    }


    // Avisos consumidos por AppPantallas cuando ya ha navegado.
    fun onNavegado() {
        uiState = uiState.copy(sesionIniciada = false, sesionCerrada = false)
    }

    fun onMensajeMostrado() {
        uiState = uiState.copy(mensaje = null, error = null)
    }

    fun prepararLogin() {
        uiState = uiState.copy(
            usuario = null,
            esInvitado = false,
            sesionCerrada = true
        )
    }


    private fun mensajeError(error: Exception): String = when (error) {
        is FirebaseAuthInvalidUserException -> "No existe una cuenta con ese correo."
        is FirebaseAuthInvalidCredentialsException -> "Correo o contraseña incorrectos."
        is FirebaseAuthUserCollisionException -> "Ya existe una cuenta con ese correo."
        is FirebaseAuthWeakPasswordException -> "La contraseña es demasiado débil."
        else -> when {
            error.localizedMessage?.contains("Permission denied", ignoreCase = true) == true ->
                "No se ha podido conectar con Firebase. Comprueba la configuración del proyecto."
            else -> "No se ha podido completar la operación. Inténtalo de nuevo."
        }
    }

}
