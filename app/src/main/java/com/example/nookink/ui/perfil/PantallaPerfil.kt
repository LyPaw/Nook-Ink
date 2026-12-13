package com.example.nookink.ui.perfil

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.nookink.model.UsuarioAuth

@Composable
fun PantallaPerfil(
    usuario: UsuarioAuth?,
    esInvitado: Boolean,
    onCerrarSesion: () -> Unit,
    onTodosLosLibros: () -> Unit,
    onPolitica: () -> Unit
) {
    var foto by remember { mutableStateOf(usuario?.fotoUrl ?: "") }
    var editandoFoto by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(contentAlignment = Alignment.BottomEnd) {
            if (foto.isNotBlank()) {
                AsyncImage(
                    model = foto,
                    contentDescription = "Foto de perfil",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(120.dp).clip(CircleShape)
                )
            } else {
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "Foto de perfil",
                    modifier = Modifier.size(120.dp)
                )
            }
            IconButton(onClick = { editandoFoto = true }) {
                Icon(Icons.Default.Edit, contentDescription = "Cambiar foto")
            }
        }
        Text(usuario?.nombre ?: "Invitado", style = MaterialTheme.typography.titleMedium)
        Text(usuario?.email ?: "", style = MaterialTheme.typography.bodyMedium)

        OutlinedButton(onClick = onCerrarSesion) {
            Text(if (esInvitado) "Iniciar Sesión" else "Cerrar sesión")
        }
        OutlinedButton(onClick = onTodosLosLibros) {
            Text("Todos los libros")
        }
        OutlinedButton(onClick = onPolitica) {
            Text("Política")
        }
    }

    if (editandoFoto) {
        AlertDialog(
            onDismissRequest = { editandoFoto = false },
            title = { Text("Cambiar foto de perfil") },
            text = {
                OutlinedTextField(
                    value = foto,
                    onValueChange = { foto = it },
                    label = { Text("URL de la imagen") },
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(onClick = { editandoFoto = false }) {
                    Text("Guardar")
                }
            }
        )
    }
}

@Composable
fun PantallaPolitica() {
    Column(Modifier.fillMaxSize().padding(24.dp)) {
        Text("Política de la aplicación", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(12.dp))
        Text(
            "Nook & Ink guarda los libros que añades en la memoria del dispositivo mientras la aplicación está abierta. " +
                    "El acceso se realiza con Firebase Authentication. Las decoraciones públicas son iguales para todos " +
                    "los usuarios y solo se pueden consultar; las decoraciones propias las añade y borra cada usuario."
        )
    }
}
