package com.example.examensito.data.repository

import com.example.examensito.data.local.FavoriteDao
import com.example.examensito.data.local.FavoriteEntity
import com.example.examensito.data.remote.HpApi
import com.example.examensito.domain.model.HpCharacter
import com.example.examensito.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CharacterRepositoryImpl(
    private val api: HpApi,
    private val favoriteDao: FavoriteDao
) : CharacterRepository {

    override suspend fun getCharacters(): Result<List<HpCharacter>> {
        return try {
            val response = api.getCharacters()
            val characters = response.map { dto ->
                HpCharacter(
                    id = dto.id,
                    name = dto.name,
                    imageUrl = dto.image ?: "",
                    description = "${dto.species} - ${dto.house}",
                    house = dto.house ?: "",
                    actor = dto.actor ?: "",
                    isFavorite = favoriteDao.isFavorite(dto.id)
                )
            }
            Result.success(characters)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getCharacterById(id: String): Result<HpCharacter> {
        return try {
            val response = api.getCharacterById(id)
            if (response.isNotEmpty()) {
                val dto = response[0]
                Result.success(
                    HpCharacter(
                        id = dto.id,
                        name = dto.name,
                        imageUrl = dto.image ?: "",
                        description = "${dto.species} - ${dto.house}",
                        house = dto.house ?: "",
                        actor = dto.actor ?: "",
                        isFavorite = favoriteDao.isFavorite(dto.id)
                    )
                )
            } else {
                Result.failure(Exception("Character not found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun toggleFavorite(character: HpCharacter) {
        val isFav = favoriteDao.isFavorite(character.id)
        val entity = FavoriteEntity(
            id = character.id,
            name = character.name,
            imageUrl = character.imageUrl,
            description = character.description,
            house = character.house,
            actor = character.actor
        )
        if (isFav) {
            favoriteDao.deleteFavorite(entity)
        } else {
            favoriteDao.insertFavorite(entity)
        }
    }

    override fun getFavoriteCharacters(): Flow<List<HpCharacter>> {
        return favoriteDao.getAllFavorites().map { entities ->
            entities.map { entity ->
                HpCharacter(
                    id = entity.id,
                    name = entity.name,
                    imageUrl = entity.imageUrl,
                    description = entity.description,
                    house = entity.house,
                    actor = entity.actor,
                    isFavorite = true
                )
            }
        }
    }
}
