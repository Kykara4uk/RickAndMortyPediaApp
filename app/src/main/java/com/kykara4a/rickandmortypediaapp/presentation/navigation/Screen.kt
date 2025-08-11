package com.kykara4a.rickandmortypediaapp.presentation.navigation

import androidx.lifecycle.SavedStateHandle
import androidx.navigation.toRoute
import com.kykara4a.rickandmortypediaapp.domain.model.Character
import kotlinx.serialization.Serializable
import kotlin.reflect.typeOf

sealed class Screen {
    @Serializable
    object CharactersScreen : Screen()
    @Serializable
    data class CharacterDetailsScreen(val character: Character) : Screen() {
        companion object {
            val typeMap = mapOf(typeOf<Character>() to serializableType<Character>())

            fun from(savedStateHandle: SavedStateHandle) =
                savedStateHandle.toRoute<CharacterDetailsScreen>(typeMap)
        }
    }
}