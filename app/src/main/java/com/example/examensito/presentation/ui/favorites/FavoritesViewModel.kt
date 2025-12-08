package com.example.examensito.presentation.ui.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examensito.domain.model.HpCharacter
import com.example.examensito.domain.usecase.GetFavoriteCharactersUseCase
import com.example.examensito.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

data class FavoritesState(
    val favorites: List<HpCharacter> = emptyList()
)

class FavoritesViewModel(
    private val getFavoriteCharactersUseCase: GetFavoriteCharactersUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(FavoritesState())
    val state: StateFlow<FavoritesState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            getFavoriteCharactersUseCase().collectLatest {
                _state.value = FavoritesState(favorites = it)
            }
        }
    }

    fun onDeleteFavorite(character: HpCharacter) {
        viewModelScope.launch {
            toggleFavoriteUseCase(character)
        }
    }
}
