package com.example.nookink.ui.formulario

data class ErroresFormulario(
    val titulo: String? = null,
    val tituloLomo: String? = null,
    val descripcion: String? = null,
    val valoracion: String? = null
)

fun validarFormulario(
    titulo: String,
    tituloLomo: String,
    descripcion: String,
    valoracion: String
): ErroresFormulario {
    val nota = valoracion.replace(',', '.').toDoubleOrNull()
    return ErroresFormulario(
        titulo = if (titulo.isBlank()) "Obligatorio" else null,
        tituloLomo = when {
            tituloLomo.isBlank() -> "Obligatorio"
            tituloLomo.length > 14 -> "Máximo 14 caracteres"
            else -> null
        },
        descripcion = if (descripcion.isBlank()) "Obligatorio" else null,
        valoracion = if (nota == null || nota !in 0.0..5.0) "Escribe un número de 0 a 5" else null
    )
}
