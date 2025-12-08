package com.example.examensito.presentation.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examensito.domain.model.HpCharacter
import com.example.examensito.domain.usecase.GetCharactersUseCase
import com.example.examensito.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class CharacterListState(
    val isLoading: Boolean = false,
    val characters: List<HpCharacter> = emptyList(),
    val allCharacters: List<HpCharacter> = emptyList(), // Store full list for filtering
    val error: String? = null,
    val searchQuery: String = ""
)

class CharacterListViewModel(
    private val getCharactersUseCase: GetCharactersUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CharacterListState())
    val state: StateFlow<CharacterListState> = _state.asStateFlow()

    init {
        loadCharacters()
    }

    private fun loadCharacters() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            val result = getCharactersUseCase()
            if (result.isSuccess) {
                val list = result.getOrDefault(emptyList())
                _state.value = _state.value.copy(
                    isLoading = false,
                    characters = list,
                    allCharacters = list
                )
            } else {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = result.exceptionOrNull()?.message ?: "Unknown error"
                )
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        val filtered = if (query.isBlank()) {
            _state.value.allCharacters
        } else {
            _state.value.allCharacters.filter {
                it.name.contains(query, ignoreCase = true) || it.house.contains(query, ignoreCase = true)
            }
        }
        _state.value = _state.value.copy(searchQuery = query, characters = filtered)
    }

    fun onToggleFavorite(character: HpCharacter) {
        viewModelScope.launch {
            toggleFavoriteUseCase(character)
            // Update local state to reflect change immediately
            val updatedAll = _state.value.allCharacters.map {
                if (it.id == character.id) it.copy(isFavorite = !it.isFavorite) else it
            }
            // Re-apply filter
            val query = _state.value.searchQuery
            val updatedFiltered = if (query.isBlank()) {
                updatedAll
            } else {
                updatedAll.filter {
                    it.name.contains(query, ignoreCase = true) || it.house.contains(query, ignoreCase = true)
                }
            }
            _state.value = _state.value.copy(allCharacters = updatedAll, characters = updatedFiltered)
        }
    }
}
