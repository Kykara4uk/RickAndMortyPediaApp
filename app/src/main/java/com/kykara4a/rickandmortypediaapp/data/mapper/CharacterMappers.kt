package com.kykara4a.rickandmortypediaapp.data.mapper

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.kykara4a.rickandmortypediaapp.data.local.entity.CharacterEntity
import com.kykara4a.rickandmortypediaapp.data.remote.dto.CharacterDto
import com.kykara4a.rickandmortypediaapp.domain.model.Character

fun CharacterDto.toEntity(gson: Gson): CharacterEntity = CharacterEntity(
    id = id,
    name = name,
    status = status,
    species = species,
    type = type,
    gender = gender,
    image = image,
    originName = origin.name,
    locationName = location.name,
    episodesJson = gson.toJson(episode)
)

fun CharacterEntity.toDomain(gson: Gson): Character = Character(
    id = id,
    name = name,
    status = status,
    species = species,
    type = type,
    gender = gender,
    image = image,
    originName = originName,
    locationName = locationName,
    episodes = gson.fromJson<List<String>>(episodesJson, object : TypeToken<List<String>>() {}.type)
        ?: emptyList()
)
