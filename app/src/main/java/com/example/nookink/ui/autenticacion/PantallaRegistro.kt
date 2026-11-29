package com.example.nookink.ui.autenticacion

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
fun PantallaRegistro(
    cargando: Boolean = false,
    error: String? = null,
    onRegistrar: (String, String, String) -> Unit,
    onVolver: () -> Unit
) {
    var nombre by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var clave by rememberSaveable { mutableStateOf("") }
    var repetir by rememberSaveable { mutableStateOf("") }
    var mostrarErrores by rememberSaveable { mutableStateOf(false) }

    val errorNombre = if (nombre.isBlank()) "Obligatorio" else null
    val errorEmail = if (!email.contains("@")) "Introduce un correo válido" else null
    val errorClave = if (clave.length < 6) "La contraseña debe tener al menos 6 caracteres" else null
    val errorRepetir = if (repetir != clave) "Las contraseñas no coinciden" else null
    val isFormValid = errorNombre == null && errorEmail == null &&
            errorClave == null && errorRepetir == null

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Crear cuenta", style = MaterialTheme.typography.headlineMedium)

            CampoAcceso(nombre, { nombre = it }, "Nombre", if (mostrarErrores) errorNombre else null)
            CampoAcceso(
                email, { email = it }, "Correo electrónico",
                if (mostrarErrores) errorEmail else null,
                KeyboardType.Email
            )
            CampoAcceso(
                clave, { clave = it }, "Contraseña",
                if (mostrarErrores) errorClave else null,
                KeyboardType.Password,
                password = true
            )
            CampoAcceso(
                repetir, { repetir = it }, "Repetir contraseña",
                if (mostrarErrores) errorRepetir else null,
                KeyboardType.Password,
                password = true
            )

            if (error != null) {
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Button(
                onClick = {
                    mostrarErrores = true
                    if (isFormValid) onRegistrar(nombre.trim(), email.trim(), clave)
                },
                enabled = !cargando,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (cargando) {
                    CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
                } else {
                    Text("Crear cuenta")
                }
            }
            TextButton(onClick = onVolver) { Text("Volver") }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PantallaRegistroPreview() {
    AppBibliotecaTheme {
        PantallaRegistro(onRegistrar = { _, _, _ -> }, onVolver = {})
    }
}
