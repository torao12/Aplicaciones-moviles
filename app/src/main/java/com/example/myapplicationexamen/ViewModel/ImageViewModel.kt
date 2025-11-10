package com.example.myapplicationexamen.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// En una app real, esta clase estaría en su propio archivo en /Data
data class Image(val id: Int, val uri: String, val description: String)

/**
 * ViewModel para la pantalla de imagen (Versión simplificada).
 *
 * Esta versión maneja una lista de imágenes EN MEMORIA.
 * No usa Base de Datos ni Repositorio para que sea más fácil de probar.
 * El ViewModel guarda la *lista* de información, no los archivos de imagen.
 */
class ImageViewModel : ViewModel() {

    // Un flujo privado que guarda la lista actual de imágenes
    private val _images = MutableStateFlow<List<Image>>(emptyList())
    // Un flujo público y de solo lectura que la UI puede observar
    val images: StateFlow<List<Image>> = _images.asStateFlow()

    private var imageCounter = 0 // Un contador simple para generar IDs únicos

    /**
     * Añade una nueva imagen (de marcador) a la lista.
     * En una app real, aquí recibirías una URI de la galería o la cámara.
     */
    fun addImage(uri: String, description: String) {
        viewModelScope.launch {
            val newImage = Image(id = imageCounter++, uri = uri, description = description)
            // Actualiza el estado añadiendo la nueva imagen a la lista actual
            _images.update { currentList -> currentList + newImage }
        }
    }

    /**
     * Elimina una imagen de la lista.
     */
    fun deleteImage(image: Image) {
        viewModelScope.launch {
            // Actualiza el estado eliminando la imagen de la lista
            _images.update { currentList -> currentList - image }
        }
    }
}

// NOTA: No necesitamos un ViewModelFactory si el ViewModel
// no tiene dependencias en el constructor (como Context o Repository).
// Como hemos simplificado el ViewModel, ya no necesitamos la Factory.