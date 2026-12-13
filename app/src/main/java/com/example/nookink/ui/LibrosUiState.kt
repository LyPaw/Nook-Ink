package com.example.nookink.ui

import androidx.compose.ui.graphics.Color
import com.example.nookink.model.Decoracion
import com.example.nookink.model.Libro

data class LibrosUiState(
    val libroList: List<Libro> = emptyList(),
    val todosLosLibros: List<Libro> = emptyList(),
    val libroToEdit: Libro? = null,
    val libroToDelete: Libro? = null,
    val isAddDialogOpen: Boolean = false,
    val userMessage: String? = null,
    val colorFondo: Color? = null,
    val decoracionesPublicas: List<Decoracion> = emptyList(),
    val decoracionesNavidad: List<Decoracion> = emptyList(),
    val esNavidad: Boolean = false,
    val misDecoraciones: List<Decoracion> = emptyList(),
    val nuevaDecoracionUrl: String = "",
    val decoraciones: Map<Int, Decoracion?> = emptyMap()
)
