package com.example.nookink.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.example.nookink.data.DecoracionRepository
import com.example.nookink.data.LibroRepository
import com.example.nookink.data.alturaLomo
import com.example.nookink.model.Decoracion
import com.example.nookink.model.Libro
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class LibrosViewModel : ViewModel() {

    var uiState by mutableStateOf(LibrosUiState())
        private set

    init {
        uiState = uiState.copy(
            libroList = LibroRepository.getLibros().filter { it.mostradoEnEstanteria },
            todosLosLibros = LibroRepository.getLibros(),
            decoracionesPublicas = DecoracionRepository.getDecoracionesPublicas(),
            decoracionesNavidad = DecoracionRepository.getDecoracionesNavidad(),
            esNavidad = SimpleDateFormat("MM", Locale.getDefault()).format(Date()) == "12",
            misDecoraciones = DecoracionRepository.getMisDecoraciones(),
            decoraciones = DecoracionRepository.getDecoracionesPorDefecto()
        )
    }

    private fun recargarLibros() {
        uiState = uiState.copy(
            libroList = LibroRepository.getLibros().filter { it.mostradoEnEstanteria },
            todosLosLibros = LibroRepository.getLibros()
        )
    }

    // Alta

    fun onAddLibroClicked() { uiState = uiState.copy(isAddDialogOpen = true) }
    fun onDismissAddDialog() { uiState = uiState.copy(isAddDialogOpen = false) }
    fun onInsertLibro(
        titulo: String, tituloLomo: String, descripcion: String,
        colorLomo: Color, valoracion: Double, imagen: String
    ) {
        val indiceNuevo = LibroRepository.getLibros().size

        LibroRepository.addLibro(
            Libro(
                id = UUID.randomUUID().toString(),
                titulo = titulo, tituloLomo = tituloLomo, descripcion = descripcion,
                colorLomo = colorLomo, valoracion = valoracion,
                tieneImagen = imagen.isNotBlank(), imagen = imagen,
                altoEnDp = alturaLomo(indiceNuevo),
                esPropio = true
            )
        )

        recargarLibros()
        uiState = uiState.copy(
            isAddDialogOpen = false,
            userMessage = "Libro añadido"
        )
    }

    // Editar

    fun onEditLibroClicked(libro: Libro) { uiState = uiState.copy(libroToEdit = libro) }
    fun onDismissEditDialog() { uiState = uiState.copy(libroToEdit = null) }
    fun onUpdateLibro(
        id: String, titulo: String, tituloLomo: String, descripcion: String,
        colorLomo: Color, valoracion: Double, imagen: String
    ) {
        val original = LibroRepository.getLibroById(id) ?: return
        LibroRepository.updateLibro(
            original.copy(
                titulo = titulo, tituloLomo = tituloLomo, descripcion = descripcion,
                colorLomo = colorLomo, valoracion = valoracion,
                tieneImagen = imagen.isNotBlank(), imagen = imagen
            )
        )
        recargarLibros()
        uiState = uiState.copy(
            libroToEdit = null,
            userMessage = "Libro actualizado"
        )
    }

    // Borrar
    fun onDeleteLibroClicked(libro: Libro) { uiState = uiState.copy(libroToDelete = libro) }
    fun onDismissDeleteDialog() { uiState = uiState.copy(libroToDelete = null) }

    fun onConfirmDeleteLibro() {
        val libro = uiState.libroToDelete ?: return
        LibroRepository.deleteLibro(libro.id)
        recargarLibros()
        uiState = uiState.copy(
            libroToDelete = null,
            userMessage = "Libro eliminado"
        )
    }
    fun onUserMessageShown() { uiState = uiState.copy(userMessage = null) }

    fun onColorFondoCambiado(color: Color?) {
        uiState = uiState.copy(colorFondo = color)
    }

    fun onMostrarEnPrincipalCambiado(libro: Libro, mostrar: Boolean) {
        LibroRepository.updateLibro(libro.copy(mostradoEnEstanteria = mostrar))
        recargarLibros()
    }
    fun onDecoracionCambiada(baldaId: Int, decoracion: Decoracion?) {
        uiState = uiState.copy(
            decoraciones = uiState.decoraciones + (baldaId to decoracion)
        )
    }
    fun onNuevaDecoracionUrlCambiada(url: String) {
        uiState = uiState.copy(nuevaDecoracionUrl = url)
    }
    fun onAnadirDecoracion() {
        val url = uiState.nuevaDecoracionUrl.trim()
        if (url.isBlank()) return
        DecoracionRepository.addDecoracion(
            Decoracion(
                nombre = "Decoración ${uiState.misDecoraciones.size + 1}",
                url = url
            )
        )
        uiState = uiState.copy(
            misDecoraciones = DecoracionRepository.getMisDecoraciones(),
            nuevaDecoracionUrl = ""
        )
    }
    fun onBorrarDecoracion(id: String) {
        DecoracionRepository.deleteDecoracion(id)
        uiState = uiState.copy(
            misDecoraciones = DecoracionRepository.getMisDecoraciones(),
            decoraciones = uiState.decoraciones.mapValues {
                if (it.value?.id == id) DecoracionRepository.hueco else it.value
            }
        )
    }
}