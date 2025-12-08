package com.example.examensito.data.remote

import retrofit2.http.GET

interface HpApi {
    @GET("api/characters")
    suspend fun getCharacters(): List<HpCharacterDto>

    @GET("api/character/{id}")
    suspend fun getCharacterById(@retrofit2.http.Path("id") id: String): List<HpCharacterDto>
}
