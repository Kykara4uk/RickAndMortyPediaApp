package com.kykara4a.rickandmortypediaapp.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Character(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val type: String,
    val gender: String,
    val image: String,
    val originName: String?,
    val locationName: String?,
    val episodes: List<String>
)
