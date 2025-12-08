package com.example.examensito.domain.repository

import com.example.examensito.domain.model.HpCharacter
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {
    suspend fun getCharacters(): Result<List<HpCharacter>>
    suspend fun getCharacterById(id: String): Result<HpCharacter>
    suspend fun toggleFavorite(character: HpCharacter)
    fun getFavoriteCharacters(): Flow<List<HpCharacter>>
}
