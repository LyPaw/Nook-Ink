package com.example.nookink.ui.autenticacion

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nookink.ui.theme.AppBibliotecaTheme

@Composable
fun PantallaRecuperarClave(
    cargando: Boolean = false,
    mensaje: String? = null,
    error: String? = null,
    onEnviar: (String) -> Unit,
    onVolver: () -> Unit
) {
    var email by rememberSaveable { mutableStateOf("") }
    var mostrarError by rememberSaveable { mutableStateOf(false) }
    val errorEmail = if (!email.contains("@")) "Introduce un correo válido" else null

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Recuperar contraseña", style = MaterialTheme.typography.headlineMedium)

            CampoAcceso(
                email, { email = it }, "Correo electrónico",
                if (mostrarError) errorEmail else null,
                KeyboardType.Email
            )

            if (mensaje != null) {
                Text(
                    text = mensaje,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            if (error != null) {
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Button(
                onClick = {
                    mostrarError = true
                    if (errorEmail == null) onEnviar(email.trim())
                },
                enabled = !cargando,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (cargando) {
                    CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
                } else {
                    Text("Enviar enlace")
                }
            }
            TextButton(onClick = onVolver) { Text("Volver") }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PantallaRecuperarClavePreview() {
    AppBibliotecaTheme {
        PantallaRecuperarClave(onEnviar = {}, onVolver = {})
    }
}
