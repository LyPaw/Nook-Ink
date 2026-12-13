package com.example.nookink.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb

// Color de fondo de toda la pantalla (beige claro).
val ColorFondoPantalla = Color(0xFFF5EFE6)

// Color de fondo de cada tarjeta (crema, casi blanco).
val ColorFondoTarjetaBalda = Color(0xFFFFFBF5)

// Color de la tabla de madera sobre la que se apoyan los libros.
val ColorTablaDeMadera = Color(0xFFC49361)

// Colores de las cabeceras y divisores de las secciones de decoraciones.
val ColorNavidad = Color(0xFF1B5E20)
val ColorPublicas = Color(0xFF1565C0)
val ColorPropias = Color(0xFF6A1B9A)

// Interior y borde de cada libro.
val ColorBordeLibro = Color.DarkGray

// Variantes oscuras para el esquema oscuro.
val ColorFondoPantallaOscuro = Color(0xFF2A2622)
val ColorFondoTarjetaBaldaOscuro = Color(0xFF3A342E)
val ColorTablaDeMaderaOscuro = Color(0xFFE0B080)
val ColorBordeLibroOscuro = Color(0xFF8A8178)

// Colores que el usuario puede elegir para el fondo de la estantería.
val ColorFondoAzul = Color(0xFF2B78E4)
val ColorFondoVerde = Color(0xFFC8E6C9)
val ColorFondoRojo = Color(0xFFFFCDD2)
val ColorFondoAmarillo = Color(0xFFFFF9C4)
val ColorFondoNaranja = Color(0xFFFFE0B2)
val ColorFondoMorado = Color(0xFFE1BEE7)
val ColorFondoRosa = Color(0xFFF8BBD0)
val ColorFondoCian = Color(0xFFB2EBF2)
val ColorFondoGris = Color(0xFFE0E0E0)
val ColorFondoMarron = Color(0xFFD7CCC8)
val ColorFondoLima = Color(0xFFE6EE9C)
val ColorFondoIndigo = Color(0xFFC5CAE9)

val ColoresFondo = listOf(
    ColorFondoPantalla,
    ColorFondoAzul,
    ColorFondoVerde,
    ColorFondoRojo,
    ColorFondoAmarillo,
    ColorFondoNaranja,
    ColorFondoMorado,
    ColorFondoRosa,
    ColorFondoCian,
    ColorFondoGris,
    ColorFondoMarron,
    ColorFondoLima,
    ColorFondoIndigo
)

val NombresColores = mapOf(
    0xFF8E3B2F.toInt() to "Marrón rojizo",
    0xFF2F6B5E.toInt() to "Verde oscuro",
    0xFF3B4A7A.toInt() to "Azul grisáceo",
    0xFF555555.toInt() to "Gris",
    0xFF9C6B1F.toInt() to "Mostaza",
    0xFFC0392B.toInt() to "Rojo",
    0xFF6B4423.toInt() to "Marrón",
    0xFF7A3B6B.toInt() to "Morado oscuro",
    0xFF1F5F3A.toInt() to "Verde bosque",
    0xFF5B2C83.toInt() to "Morado",
    0xFFA23B5E.toInt() to "Rosa oscuro",
    0xFF2E5A7A.toInt() to "Azul acero",
    0xFF4A3B2A.toInt() to "Marrón oscuro",
    0xFF7B1E1E.toInt() to "Rojo oscuro",
    0xFF35553B.toInt() to "Verde oliva",
    0xFF86334D.toInt() to "Vino"
)

fun nombreColor(color: Color): String =
    NombresColores[color.toArgb()] ?: "Personalizado"