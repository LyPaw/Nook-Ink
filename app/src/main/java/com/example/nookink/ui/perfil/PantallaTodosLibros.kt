package com.example.nookink.ui.perfil

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nookink.model.Libro
import com.example.nookink.ui.theme.nombreColor

@Composable
fun PantallaTodosLibros(
    libros: List<Libro>,
    onMostrarCambiado: (Libro, Boolean) -> Unit,
    onBorrar: (Libro) -> Unit,
    onEditar: (Libro) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        itemsIndexed(libros, key = { _, libro -> libro.id }) { indice, libro ->
            ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Libro ${indice + 1} · Mostrar en Principal",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Switch(
                            checked = libro.mostradoEnEstanteria,
                            onCheckedChange = { onMostrarCambiado(libro, it) }
                        )
                    }
                    Text("Título: ${libro.titulo}")
                    Text("Título del lomo: ${libro.tituloLomo}")
                    Text("Descripción: ${libro.descripcion}")
                    Text("Color del lomo: ${nombreColor(libro.colorLomo)}")
                    Text("Valoración: ${libro.valoracion}")
                    Text("Imagen de portada: ${if (libro.tieneImagen) libro.imagen else "Sin imagen"}")
                    Text(
                        if (libro.esPropio) "Libro propio" else "Libro de prueba",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        OutlinedButton(onClick = { onBorrar(libro) }) { Text("Borrar") }
                        OutlinedButton(onClick = { onEditar(libro) }) { Text("Editar") }
                    }
                }
            }
        }
    }
}
