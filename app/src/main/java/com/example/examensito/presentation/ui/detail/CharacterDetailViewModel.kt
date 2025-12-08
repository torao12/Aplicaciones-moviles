package com.example.examensito.presentation.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examensito.domain.model.HpCharacter
import com.example.examensito.domain.usecase.GetCharacterByIdUseCase
import com.example.examensito.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class DetailState(
    val character: HpCharacter? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

class CharacterDetailViewModel(
    private val getCharacterByIdUseCase: GetCharacterByIdUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(DetailState())
    val state: StateFlow<DetailState> = _state.asStateFlow()

    fun loadCharacter(id: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            // Note: In real app we might fetch from API if not locally found, 
            // but repository logic should handle that.
            // Our current repository implementation is a placeholder for getById, so this might fail.
            // See implementation note in Repository.
            
            // For now, let's assume valid mock or implementation.
             val result = getCharacterByIdUseCase(id)
             if (result.isSuccess) {
                 _state.value = _state.value.copy(isLoading = false, character = result.getOrNull())
             } else {
                 _state.value = _state.value.copy(isLoading = false, error = "Character not found")
             }
        }
    }

    fun onToggleFavorite() {
        val char = _state.value.character ?: return
        viewModelScope.launch {
            toggleFavoriteUseCase(char)
            _state.value = _state.value.copy(
                character = char.copy(isFavorite = !char.isFavorite)
            )
        }
    }
}
