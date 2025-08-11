package com.kykara4a.rickandmortypediaapp.domain.usecase

import androidx.paging.PagingData
import com.kykara4a.rickandmortypediaapp.domain.model.Character
import com.kykara4a.rickandmortypediaapp.domain.model.CharacterFilters
import com.kykara4a.rickandmortypediaapp.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow

class GetCharactersUseCase(private val repository: CharacterRepository) {
    operator fun invoke(
        name: String?,
        filters: CharacterFilters = CharacterFilters(),
    ): Flow<PagingData<Character>> {
        return repository.getCharactersPaged(name, filters)
    }
}
