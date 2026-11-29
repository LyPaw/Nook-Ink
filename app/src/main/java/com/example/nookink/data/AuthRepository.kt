package com.example.nookink.data

import com.example.nookink.model.UsuarioAuth
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import kotlinx.coroutines.tasks.await

// Repositorio de acceso: es el único sitio que habla con Firebase Authentication.
object AuthRepository {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    // Devuelve el usuario con sesión iniciada, o null si no la hay.
    fun usuarioActual(): UsuarioAuth? = auth.currentUser?.let { usuario ->
        UsuarioAuth(
            nombre = usuario.displayName ?: usuario.email?.substringBefore("@"),
            email = usuario.email.orEmpty(),
            fotoUrl = usuario.photoUrl?.toString()
        )
    }

    suspend fun iniciarSesion(email: String, clave: String) {
        auth.signInWithEmailAndPassword(email, clave).await()
    }

    suspend fun registrar(nombre: String, email: String, clave: String) {
        val resultado = auth.createUserWithEmailAndPassword(email, clave).await()

        // Guardamos el nombre para poder mostrarlo en la cabecera del menú.
        val cambio = UserProfileChangeRequest.Builder()
            .setDisplayName(nombre)
            .build()
        resultado.user?.updateProfile(cambio)?.await()
    }

    suspend fun recuperarClave(email: String) {
        auth.sendPasswordResetEmail(email).await()
    }

    fun cerrarSesion() {
        auth.signOut()
    }
}
