package com.example.nookink.ui.estanteria

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.nookink.model.Decoracion
import com.example.nookink.ui.theme.ColorNavidad
import com.example.nookink.ui.theme.ColorPropias
import com.example.nookink.ui.theme.ColorPublicas

@Composable
fun PantallaDecoracion(
    baldaId: Int,
    publicas: List<Decoracion>,
    propias: List<Decoracion>,
    navidad: List<Decoracion>,
    hueco: Decoracion,
    seleccionada: Decoracion?,
    nuevaUrl: String,
    onUrlCambiada: (String) -> Unit,
    onAnadir: () -> Unit,
    onBorrar: (String) -> Unit,
    onSeleccionar: (Decoracion) -> Unit,
) {
    var decoracionABorrar by remember { mutableStateOf<Decoracion?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Decoración de la balda $baldaId",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(16.dp))

        if (navidad.isNotEmpty()) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ColorNavidad)
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Edición Navidad",
                    style = MaterialTheme.typography.headlineLarge,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }

            HorizontalDivider(
                color = ColorNavidad,
                thickness = 2.dp
            )

            navidad.chunked(2).forEach { fila ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    fila.forEach { decoracion ->
                        TarjetaDecoracion(
                            decoracion = decoracion,
                            seleccionada = seleccionada,
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onSeleccionar(decoracion) }
                        )
                    }
                }
            }

            HorizontalDivider(
                color = ColorNavidad,
                thickness = 2.dp
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(ColorPublicas)
                .padding(vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Públicas (solo se pueden consultar)",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                textAlign = TextAlign.Center
            )
        }

        HorizontalDivider(
            color = ColorPublicas,
            thickness = 2.dp
        )

        (publicas + hueco).chunked(2).forEach { fila ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                fila.forEach { decoracion ->
                    TarjetaDecoracion(
                        decoracion = decoracion,
                        seleccionada = seleccionada,
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onSeleccionar(decoracion) }
                    )
                }
            }
        }
        HorizontalDivider(
            color = ColorPublicas,
            thickness = 2.dp
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(ColorPropias)
                .padding(vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Propias (puedes añadir y borrar)",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                textAlign = TextAlign.Center
            )
        }

        HorizontalDivider(
            color = ColorPropias,
            thickness = 2.dp
        )

        if (propias.isEmpty()) {
            Text(
                "Todavía no has añadido decoraciones propias.",
                style = MaterialTheme.typography.bodyMedium
            )
        }

        propias.chunked(2).forEach { fila ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                fila.forEach { decoracion ->
                    Box(modifier = Modifier.weight(1f)) {
                        TarjetaDecoracion(
                            decoracion = decoracion,
                            seleccionada = seleccionada,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onSeleccionar(decoracion) }
                        )
                        IconButton(
                            onClick = { decoracionABorrar = decoracion },
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .size(36.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .background(
                                        Color.Black.copy(alpha = 0.65f),
                                        CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Borrar decoración propia",
                                    modifier = Modifier.size(20.dp),
                                    tint = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }

        HorizontalDivider(
            color = ColorPropias,
            thickness = 2.dp
        )

        OutlinedTextField(
            value = nuevaUrl,
            onValueChange = onUrlCambiada,
            label = { Text("URL de la imagen") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(onClick = onAnadir) {
            Text("Añadir decoración propia")
        }
    }

    decoracionABorrar?.let { decoracion ->
        AlertDialog(
            onDismissRequest = { decoracionABorrar = null },
            title = { Text("Borrar decoración") },
            text = {
                Text("¿Quieres borrar la decoración \"${decoracion.nombre}\" de tus decoraciones propias?")
            },
            confirmButton = {
                TextButton(onClick = {
                    onBorrar(decoracion.id)
                    decoracionABorrar = null
                }) {
                    Text("Borrar")
                }
            },
            dismissButton = {
                TextButton(onClick = { decoracionABorrar = null }) {
                    Text("Cancelar")
                }
            }
        )
    }
}


@Composable
private fun TarjetaDecoracion(
    decoracion: Decoracion,
    seleccionada: Decoracion?,
    modifier: Modifier
) {
    Box(
        modifier = modifier.height(140.dp),
        contentAlignment = Alignment.Center
    ) {
        when {
            decoracion.url != null -> {
                AsyncImage(
                    model = decoracion.url,
                    contentDescription = decoracion.nombre,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize()
                )
            }
            decoracion.resId != null -> {
                androidx.compose.foundation.Image(
                    painter = painterResource(id = decoracion.resId!!),
                    contentDescription = decoracion.nombre,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize()
                )
            }
            else -> {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Dejar el hueco vacío",
                    modifier = Modifier.size(64.dp)
                )
            }
        }

        if (decoracion.id == seleccionada?.id) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(6.dp)
                    .size(32.dp)
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.85f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Decoración seleccionada",
                    modifier = Modifier.size(20.dp),
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
