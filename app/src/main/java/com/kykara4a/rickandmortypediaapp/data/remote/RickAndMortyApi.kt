package com.kykara4a.rickandmortypediaapp.data.remote

import com.kykara4a.rickandmortypediaapp.data.remote.dto.CharacterResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface RickAndMortyApi {
    /**
     * Fetch a paginated list of Rick and Morty characters.
     * @param page Page number (optional, default 1)
     * @param name Filter by name (optional)
     * @param status Filter by status (alive, dead, unknown; optional)
     * @param species Filter by species (optional)
     * @param type Filter by type (optional)
     * @param gender Filter by gender (female, male, genderless, unknown; optional)
     */
    @GET("character")
    suspend fun getCharacters(
        @Query("page") page: Int? = null,
        @Query("name") name: String? = null,
        @Query("status") status: String? = null,
        @Query("species") species: String? = null,
        @Query("type") type: String? = null,
        @Query("gender") gender: String? = null
    ): CharacterResponseDto
}
