package com.kykara4a.rickandmortypediaapp.domain.repository

import androidx.paging.PagingData
import com.kykara4a.rickandmortypediaapp.domain.model.Character
import com.kykara4a.rickandmortypediaapp.domain.model.CharacterFilters
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {
    fun getCharactersPaged(
        name: String?,
        filters: CharacterFilters,
    ): Flow<PagingData<Character>>

    suspend fun clearCache()
}
