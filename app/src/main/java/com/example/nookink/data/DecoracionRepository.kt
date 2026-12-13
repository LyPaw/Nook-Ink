package com.example.nookink.data

import com.example.nookink.R
import com.example.nookink.model.Decoracion

object DecoracionRepository {

    // Comunes: iguales para todos los usuarios. List = no se pueden borrar.
    private val decoracionesPublicas = listOf(
        Decoracion(id = "gato", nombre = "Gato", resId = R.drawable.gato),
        Decoracion(id = "planta", nombre = "Planta", resId = R.drawable.planta),
        Decoracion(id = "barco", nombre = "Barco", resId = R.drawable.botella),
        Decoracion(id = "vela", nombre = "Vela", resId = R.drawable.vela),
        Decoracion(id = "lampara_turca", nombre = "Lampara-Turca", resId = R.drawable.lampara_turca),
        Decoracion(id = "lampara_banquero", nombre = "Lampara-Banquero", resId = R.drawable.lampara_banquero),
        Decoracion(id = "lampara_sal", nombre = "Lampara-Sal", resId = R.drawable.lampara_sal)
    )

    // De temporada: solo se muestran en diciembre. También son de solo lectura.
    private val decoracionesNavidad = listOf(
        Decoracion(id = "navidad_arbol", nombre = "Navidad", resId = R.drawable.navidad_arbol),
        Decoracion(id = "navidad_bola", nombre = "Navidad", resId = R.drawable.navidad_bola),
        Decoracion(id = "navidad_papaNoel", nombre = "Navidad", resId = R.drawable.navidad_papanoel),
        Decoracion(id = "navidad_gato", nombre = "Navidad", resId = R.drawable.navidad_gato),
        )

    // Hueco vacío del prototipo (sin imagen).
    val hueco = Decoracion(id = "hueco", nombre = "Sin decoración")

    // Propias: las añade el usuario; sí se pueden borrar.
    private val misDecoraciones = mutableListOf<Decoracion>()

    fun getDecoracionesPublicas(): List<Decoracion> = decoracionesPublicas
    fun getDecoracionesNavidad(): List<Decoracion> = decoracionesNavidad
    fun getGato(): Decoracion = decoracionesPublicas.first { it.id == "gato" }
    fun getMisDecoraciones(): List<Decoracion> = misDecoraciones.toList()

    fun getDecoracionesPorDefecto(): Map<Int, Decoracion?> = mapOf(
        1 to getGato(),
        3 to decoracionesPublicas.first { it.id == "planta" }
    )

    fun addDecoracion(decoracion: Decoracion) { misDecoraciones.add(decoracion) }
    fun deleteDecoracion(id: String) { misDecoraciones.removeAll { it.id == id } }
}
