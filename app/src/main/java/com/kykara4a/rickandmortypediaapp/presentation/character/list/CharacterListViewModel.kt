package com.kykara4a.rickandmortypediaapp.presentation.character.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kykara4a.rickandmortypediaapp.domain.model.CharacterFilters
import com.kykara4a.rickandmortypediaapp.domain.usecase.GetCharactersUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.kykara4a.rickandmortypediaapp.domain.model.Character
import kotlinx.coroutines.Dispatchers

sealed class CharacterListIntent {
    data class Search(val search: String) : CharacterListIntent()
    data class Filter(val filters: CharacterFilters) : CharacterListIntent()
    data class Navigate(val character: Character) : CharacterListIntent()
    object Load : CharacterListIntent()
}

data class CharacterListState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val characters: Flow<PagingData<Character>>? = null,
    val search: String = "",
    val filters: CharacterFilters = CharacterFilters(),
)

class CharacterListViewModel(
    private val getCharactersUseCase: GetCharactersUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(CharacterListState(isLoading = true))
    val state = _state.asStateFlow()

    init {
        onIntent(CharacterListIntent.Load)
    }

    fun onIntent(intent: CharacterListIntent) {
        when (intent) {
            is CharacterListIntent.Load -> loadCharacters()
            is CharacterListIntent.Search -> {
                _state.value = state.value.copy(search = intent.search)
                loadCharacters()
            }

            is CharacterListIntent.Filter -> {
                _state.value = state.value.copy(filters = intent.filters)
                loadCharacters()
            }
            else -> Unit
        }
    }

    private fun loadCharacters() {
        _state.value = state.value.copy(isLoading = true, error = null)
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val resultFlow = getCharactersUseCase(
                    name = state.value.search.ifBlank { null },
                    filters = state.value.filters,
                ).cachedIn(viewModelScope)
                _state.value = state.value.copy(characters = resultFlow, isLoading = false)
            } catch (e: Exception) {
                _state.value = state.value.copy(isLoading = false, error = e.message)
            }
        }
    }
}
