package com.example.examensito.domain.usecase

import com.example.examensito.domain.model.HpCharacter
import com.example.examensito.domain.repository.CharacterRepository


class GetCharactersUseCase(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(): Result<List<HpCharacter>> {
        return repository.getCharacters()
    }
}

class GetCharacterByIdUseCase(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(id: String): Result<HpCharacter> {
        return repository.getCharacterById(id)
    }
}

class ToggleFavoriteUseCase(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(character: HpCharacter) {
        repository.toggleFavorite(character)
    }
}

class GetFavoriteCharactersUseCase(
    private val repository: CharacterRepository
) {
    operator fun invoke() = repository.getFavoriteCharacters()
}
