package com.example.nookink.ui.navegacion

object Rutas {
    const val ESTANTERIA = "estanteria"
    const val DETALLE = "detalle/{libroId}"
    const val FORMULARIO = "formulario"

    const val ACERCA_DE = "acercaDe"


    fun detalle(id: String) = "detalle/$id"

}