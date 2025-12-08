package com.example.examensito.domain.model

data class HpCharacter(
    val id: String,
    val name: String,
    val imageUrl: String,
    val description: String = "",
    val house: String = "",
    val actor: String = "",
    val isFavorite: Boolean = false
)
