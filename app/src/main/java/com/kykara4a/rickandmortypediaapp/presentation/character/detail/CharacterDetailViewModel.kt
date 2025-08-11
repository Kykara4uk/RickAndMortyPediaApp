package com.kykara4a.rickandmortypediaapp.presentation.character.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.kykara4a.rickandmortypediaapp.presentation.navigation.Screen
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.kykara4a.rickandmortypediaapp.domain.model.Character

class CharacterDetailViewModel(
    savedStateHandle: SavedStateHandle,
): ViewModel() {
    private val character = Screen.CharacterDetailsScreen.from(savedStateHandle).character

    private val _state = MutableStateFlow(character)
    val state: StateFlow<Character> = _state
}