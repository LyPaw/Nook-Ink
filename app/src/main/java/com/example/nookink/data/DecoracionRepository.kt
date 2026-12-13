package com.example.nookink.data

import com.example.nookink.R
import com.example.nookink.model.Decoracion

object DecoracionRepository {

    // Comunes: iguales para todos los usuarios. List = no se pueden borrar.
    private val decoracionesPublicas = listOf(
        Decoracion(id = "gato", nombre = "Gato", resId = R.drawable.gato),
        Decoracion(id = "planta", nombre = "Planta", resId = R.drawable.planta),
        Decoracion(id = "barco", nombre = "Barco", resId = R.drawable.botella)
    )

    // Hueco vacío del prototipo (sin imagen).
    val hueco = Decoracion(id = "hueco", nombre = "Sin decoración")

    // Propias: las añade el usuario; sí se pueden borrar.
    private val misDecoraciones = mutableListOf<Decoracion>()

    fun getDecoracionesPublicas(): List<Decoracion> = decoracionesPublicas
    fun getGato(): Decoracion = decoracionesPublicas.first { it.id == "gato" }
    fun getMisDecoraciones(): List<Decoracion> = misDecoraciones.toList()

    fun getDecoracionesPorDefecto(): Map<Int, Decoracion?> = mapOf(
        1 to getGato(),
        3 to decoracionesPublicas.first { it.id == "planta" }
    )

    fun addDecoracion(decoracion: Decoracion) { misDecoraciones.add(decoracion) }
    fun deleteDecoracion(id: String) { misDecoraciones.removeAll { it.id == id } }
}
