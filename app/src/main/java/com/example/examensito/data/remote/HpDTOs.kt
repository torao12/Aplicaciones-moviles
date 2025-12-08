package com.example.examensito.data.remote

import com.google.gson.annotations.SerializedName

data class HpCharacterDto(
    val id: String,
    val name: String,
    val house: String?,
    val species: String?,
    val actor: String?,
    val image: String?
)
