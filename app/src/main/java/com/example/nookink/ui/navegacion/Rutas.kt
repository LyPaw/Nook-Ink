package com.example.nookink.ui.navegacion

object Rutas {
    const val AUTH = "auth"
    const val PRINCIPAL = "principal"

    const val LOGIN = "login"
    const val REGISTRO = "registro"
    const val RECUPERAR_CLAVE = "recuperar_clave"

    const val ESTANTERIA = "estanteria"
    const val DETALLE = "detalle/{libroId}"
    const val FORMULARIO = "formulario"
    const val ACERCA_DE = "acercaDe"

    const val PERFIL = "perfil"
    const val TODOS_LIBROS = "todos_libros"
    const val POLITICA = "politica"
    const val DECORACION = "decoracion/{baldaId}"


    fun detalle(id: String) = "detalle/$id"
    fun decoracion(baldaId: Int) = "decoracion/$baldaId"
}
