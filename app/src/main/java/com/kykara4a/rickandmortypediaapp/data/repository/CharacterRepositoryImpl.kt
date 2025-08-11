package com.kykara4a.rickandmortypediaapp.data.repository

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.google.gson.Gson
import com.kykara4a.rickandmortypediaapp.data.local.dao.CharacterDao
import com.kykara4a.rickandmortypediaapp.data.local.transaction.DatabaseTransactionRunner
import com.kykara4a.rickandmortypediaapp.data.mapper.toDomain
import com.kykara4a.rickandmortypediaapp.data.paging.CharacterRemoteMediator
import com.kykara4a.rickandmortypediaapp.data.remote.RickAndMortyApi
import com.kykara4a.rickandmortypediaapp.domain.model.Character
import com.kykara4a.rickandmortypediaapp.domain.model.CharacterFilters
import com.kykara4a.rickandmortypediaapp.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CharacterRepositoryImpl(
    private val api: RickAndMortyApi,
    private val dao: CharacterDao,
    private val gson: Gson,
    private val transactionRunner: DatabaseTransactionRunner,
) : CharacterRepository {

    @OptIn(ExperimentalPagingApi::class)
    override fun getCharactersPaged(
        name: String?,
        filters: CharacterFilters,
    ): Flow<PagingData<Character>> = Pager(
        config = PagingConfig(pageSize = 20),
        remoteMediator = CharacterRemoteMediator(dao, api, gson, transactionRunner, name, filters),
        pagingSourceFactory = {
            dao.getCharactersPagingSource(
                name = name,
                status = filters.status,
                species = filters.species,
                type = filters.type,
                gender = filters.gender
            )
        }
    ).flow.map { pagingData ->
        pagingData.map { it.toDomain(gson) }
    }

    override suspend fun clearCache() = dao.clearAll()
}
