package com.example.nookink.ui.navegacion

object Rutas {
    // Rutas de los grupos
    const val AUTH = "auth"
    const val PRINCIPAL = "principal"

    // Rutas del acceso
    const val LOGIN = "login"
    const val REGISTRO = "registro"
    const val RECUPERAR_CLAVE = "recuperar_clave"

    // Rutas del área principal
    const val ESTANTERIA = "estanteria"
    const val DETALLE = "detalle/{libroId}"
    const val FORMULARIO = "formulario"
    const val ACERCA_DE = "acercaDe"

    fun detalle(id: String) = "detalle/$id"

}