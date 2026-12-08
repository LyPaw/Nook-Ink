package com.example.nookink.ui

import androidx.compose.ui.graphics.Color
import com.example.nookink.R
import com.example.nookink.model.Libro

data class LibrosUiState(
    val libroList: List<Libro> = emptyList(),
    val libroToEdit: Libro? = null,
    val libroToDelete: Libro? = null,
    val isAddDialogOpen: Boolean = false,
    val isDecoracionDialogOpen: Boolean = false,
    val decoracionEnEdicion: Int? = null,
    val userMessage: String? = null,
    val colorFondo: Color? = null,
    val decoraciones: Map<Int, Int?> = mapOf(
        1 to R.drawable.gato,
        3 to R.drawable.planta
    )
)