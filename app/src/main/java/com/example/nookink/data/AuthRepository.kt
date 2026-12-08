package com.example.nookink.data

import android.content.Context
import com.example.nookink.R
import com.example.nookink.model.UsuarioAuth
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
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

    // Obtiene el token de Google usando Credential Manager.
    suspend fun obtenerIdTokenGoogle(context: Context): String {
        val googleIdOption = GetGoogleIdOption.Builder()
            .setServerClientId(context.getString(R.string.default_web_client_id))
            .setFilterByAuthorizedAccounts(false)
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        val resultado = CredentialManager.create(context).getCredential(
            context = context,
            request = request
        )

        val credencial = resultado.credential

        if (credencial is CustomCredential &&
            credencial.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
        ) {
            return GoogleIdTokenCredential.createFrom(credencial.data).idToken
        }

        throw Exception("La credencial devuelta no es de Google.")
    }


    // Canjea el token de Google por una credencial de Firebase.
    suspend fun iniciarConGoogle(idToken: String) {
        val credencial = GoogleAuthProvider.getCredential(idToken, null)
        auth.signInWithCredential(credencial).await()
    }

    fun cerrarSesion() {
        auth.signOut()
    }
}
