package com.kykara4a.rickandmortypediaapp.data.paging

import android.util.Log
import androidx.core.net.toUri
import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import com.google.gson.Gson
import com.kykara4a.rickandmortypediaapp.data.local.dao.CharacterDao
import com.kykara4a.rickandmortypediaapp.data.local.entity.CharacterEntity
import com.kykara4a.rickandmortypediaapp.data.local.transaction.DatabaseTransactionRunner
import com.kykara4a.rickandmortypediaapp.data.mapper.toEntity
import com.kykara4a.rickandmortypediaapp.data.remote.RickAndMortyApi
import com.kykara4a.rickandmortypediaapp.domain.model.CharacterFilters
import retrofit2.HttpException
import java.io.IOException

@OptIn(ExperimentalPagingApi::class)
class CharacterRemoteMediator(
    private val dao: CharacterDao,
    private val api: RickAndMortyApi,
    private val gson: Gson,
    private val transactionRunner: DatabaseTransactionRunner,
    private val name: String?,
    private val filters: CharacterFilters,
): RemoteMediator<Int, CharacterEntity>() {

    private var nextPage = 1

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, CharacterEntity>
    ): MediatorResult {
        return try {
            val loadKey = when(loadType) {
                LoadType.REFRESH -> 1
                LoadType.PREPEND -> return MediatorResult.Success(endOfPaginationReached = true)
                LoadType.APPEND -> nextPage
            }
            val apiResult = api.getCharacters(loadKey, name, filters.status, filters.species, filters.type, filters.gender)
            val characters = apiResult.results

            transactionRunner.invoke {
                if (loadType == LoadType.REFRESH) {
                    dao.clearAll()
                }

                if (characters.isNotEmpty()) {
                    dao.upsertAll(characters.map { it.toEntity(gson) })
                }
            }

            val endOfPaginationReached = apiResult.info.next == null
            nextPage = apiResult.info.next?.toUri()?.getQueryParameter("page")?.toInt() ?: 1
            MediatorResult.Success(endOfPaginationReached = endOfPaginationReached)
        } catch (e: IOException) {
            MediatorResult.Error(e)
        } catch (e: HttpException) {
            MediatorResult.Error(e)
        }
    }

}