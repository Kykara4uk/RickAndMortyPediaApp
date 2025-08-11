package com.kykara4a.rickandmortypediaapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo

@Entity(tableName = "characters")
data class CharacterEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val type: String,
    val gender: String,
    val image: String,
    @ColumnInfo(name = "origin_name") val originName: String?,
    @ColumnInfo(name = "location_name") val locationName: String?,
    @ColumnInfo(name = "episodes_json") val episodesJson: String // episodes as JSON string
)
