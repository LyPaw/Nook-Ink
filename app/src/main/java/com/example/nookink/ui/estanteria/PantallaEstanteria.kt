package com.example.nookink.ui.estanteria

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nookink.model.Libro
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import coil.compose.AsyncImage
import com.example.nookink.R
import com.example.nookink.data.DecoracionRepository
import com.example.nookink.model.Decoracion
import com.example.nookink.ui.theme.AppBibliotecaTheme


// Cada balda sabe cuántos libros caben (6 o 3) y si lleva el libro "+" para añadir.
private data class Balda(
    val id: Int,
    val libros: List<Libro>,
    val capacidad: Int,
    val conBotonAnadir: Boolean = false)

private fun crearBaldas(libros: List<Libro>): List<Balda> {

    val baldas = mutableListOf<Balda>()
    var baldaActual = mutableListOf<Libro>()
    var capacidad = 5 // Un sitio reservado para la cuerda.
    var numero = 0 //Esto es para el id

    libros.forEach { libro ->
        baldaActual.add(libro)

        if (baldaActual.size == capacidad) {
            baldas.add(Balda(numero++, baldaActual, capacidad))
            baldaActual = mutableListOf()
            capacidad = when (capacidad) {
                5 -> 3
                3 -> 6
                else -> 3
            }
        }
    }

    // La última balda (a medias, o una nueva si la anterior se llenó) lleva el libro "+".
    // Así también hay botón de añadir con la estantería vacía.
    baldas.add(Balda(numero, baldaActual, capacidad, conBotonAnadir = true))

    return baldas
}

// Pantalla principal: una lista vertical con una tarjeta por balda.
// Avisa con onLibroClick cuando se pulsa un libro.
@Composable
fun PantallaEstanteria(
    libros: List<Libro>,
    onLibroClick: (Libro) -> Unit,
    onAddClick: () -> Unit,
    onAbrirMenu: () -> Unit,
    colorFondo: Color,
    decoraciones: Map<Int, Decoracion?>,
    onDecoracionClick: (Int) -> Unit,
    estadoDeLaLista: LazyListState = rememberLazyListState(),
) {
    val baldas = remember(libros) { crearBaldas(libros) }

    // El Scaffold principal de AppPantallas ya aplica el padding de las barras del sistema.
    Box(modifier = Modifier.fillMaxSize().background(colorFondo)) {
        LazyColumn(
            state = estadoDeLaLista,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (libros.isEmpty()) {
                item {
                    Text(
                        "Todavía no hay libros. Pulsa + para añadir uno.",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            itemsIndexed(baldas, key = { _, balda -> balda.id }) { index, balda ->
                TarjetaDeBalda(
                    balda = balda,
                    numeroBalda = index + 1,
                    onLibroClick = onLibroClick,
                    onAddClick = onAddClick,
                    decoraciones = decoraciones,
                    onDecoracionClick = { onDecoracionClick(balda.id) }
                )
            }
        }
        // Cuerda del prototipo: abre el menú lateral
        Image(
                painter = painterResource(id = R.drawable.cuerda),
                contentDescription = "Abrir menú",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 25.dp)
                    .height(170.dp)
                    .clickable(onClick = onAbrirMenu)
        )
    }
}


// Tarjeta de Material con una balda: la fila de libros y la tabla de madera.
@Composable
private fun TarjetaDeBalda(
    balda: Balda,
    numeroBalda: Int,
    onLibroClick: (Libro) -> Unit,
    onAddClick: () -> Unit,
    decoraciones: Map<Int, Decoracion?>,
    onDecoracionClick: (Int) -> Unit
) {
    // Si no hay entrada para esta balda, usa el gato por defecto.
    // Si el usuario eligió "sin decoración", el mapa sí contiene la clave con valor null.
    val imagenDecoracion = if (decoraciones.containsKey(balda.id)) {
        decoraciones[balda.id]
    } else {
        DecoracionRepository.getGato()
    }

    val hayDecoracion = balda.capacidad == 3
    val decoracionALaIzquierda = (numeroBalda / 2) % 2 == 1
    val huecos = balda.capacidad - balda.libros.size - if (balda.conBotonAnadir) 1 else 0

    ElevatedCard(modifier = Modifier.fillMaxWidth()) {

        // El color de fondo de la tarjeta va aquí, antes del padding para que cubra también el margen.
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(12.dp)
        ) {

            // Todos apoyados abajo. Cada libro pesa 1; la decoración pesa 3.
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(145.dp),
                horizontalArrangement = Arrangement.spacedBy(3.dp),
                verticalAlignment = Alignment.Bottom
            ) {

                if (hayDecoracion && decoracionALaIzquierda) {
                    DecoracionEnBalda(
                        modifier = Modifier.weight(3f),
                        imagen = imagenDecoracion,
                        onClick = { onDecoracionClick(balda.id) }
                    )
                }

                // La cuerda ocupa el primer sitio de la primera balda.
                if (numeroBalda == 1) {
                    Spacer(Modifier.weight(1f))
                }

                balda.libros.forEach { libro ->
                    LomoDeLibro(libro, Modifier.weight(1f), onClick = { onLibroClick(libro) })
                }

                // El libro "+": ocupa el primer sitio libre, como un libro más.
                if (balda.conBotonAnadir) {
                    LomoAnadir(Modifier.weight(1f), onClick = onAddClick)
                }

                // Balda incompleta: un hueco del ancho de los libros que faltan.
                if (huecos > 0) Spacer(Modifier.weight(huecos.toFloat()))

                if (hayDecoracion && !decoracionALaIzquierda) {
                    DecoracionEnBalda(
                        modifier = Modifier.weight(3f),
                        imagen = imagenDecoracion,
                        onClick = { onDecoracionClick(balda.id) }
                    )
                }
            }

            // Tabla de madera bajo los libros: una caja de 8 dp de alto de color madera.
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .background(MaterialTheme.colorScheme.primary)
            )
        }
    }
}


// Lomo de un libro: rectángulo de su color con el título escrito en vertical.
@Composable
private fun LomoDeLibro(libro: Libro, modifier: Modifier, onClick: () -> Unit) {

    Box(
        modifier = modifier
            .height(libro.altoEnDp.dp)
            .clickable(onClick = onClick)
            .background(libro.colorLomo)
            .border(1.dp, MaterialTheme.colorScheme.outline),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = libro.tituloLomo,
            color = Color.White,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier
                .wrapContentWidth(unbounded = true)
                .rotate(90f)
        )
    }
}

// Libro "+" para añadir: misma silueta que un lomo (rectángulo con borde) y un + en el centro.
@Composable
private fun LomoAnadir(modifier: Modifier, onClick: () -> Unit) {

    Box(
        modifier = modifier
            .height(110.dp)
            .clickable(onClick = onClick)
            .background(MaterialTheme.colorScheme.primaryContainer)
            .border(1.dp, MaterialTheme.colorScheme.outline),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "+",
            color = MaterialTheme.colorScheme.onPrimaryContainer,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
    }
}


// Imagen decorativa de la balda (la fila ya la apoya abajo).
// ContentScale.Fit muestra la imagen entera sin recortarla al girar el móvil.
@Composable
private fun DecoracionEnBalda(
    modifier: Modifier,
    imagen: Decoracion?,
    onClick: () -> Unit
) {
    if (imagen?.url != null || imagen?.resId != null) {
        Box(
            modifier = modifier.height(130.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            if (imagen.url != null) {
                AsyncImage(
                    model = imagen.url,
                    contentDescription = null,
                    alignment = Alignment.BottomCenter,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .clickable(onClick = onClick)
                )
            } else {
                Image(
                    painter = painterResource(id = imagen.resId!!),
                    contentDescription = null,
                    alignment = Alignment.BottomCenter,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .clickable(onClick = onClick)
                )
            }
        }
    } else {
        Spacer(
            modifier = modifier
                .height(130.dp)
                .clickable(onClick = onClick)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PantallaEstanteriaPreview() {
    AppBibliotecaTheme {
        PantallaEstanteria(
            libros = List(8) { i ->
                Libro(
                    id = "$i",
                    titulo = "Libro $i",
                    tituloLomo = "Libro $i",
                    descripcion = "Descripción de ejemplo",
                    colorLomo = Color(0xFF3B4A7A),
                    valoracion = 4.0
                )
            },
            onLibroClick = {},
            onAddClick = {},
            onAbrirMenu = {},
            colorFondo = Color(0xFFF5EFE6),
            decoraciones = mapOf(
                1 to Decoracion(id = "gato", nombre = "Gato", resId = R.drawable.gato),
                3 to Decoracion(id = "planta", nombre = "Planta", resId = R.drawable.planta)
            ),
            onDecoracionClick = {}

        )
    }
}

