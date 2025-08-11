package com.kykara4a.rickandmortypediaapp.domain.usecase

import androidx.paging.PagingData
import com.kykara4a.rickandmortypediaapp.domain.model.Character
import com.kykara4a.rickandmortypediaapp.domain.model.CharacterFilters
import com.kykara4a.rickandmortypediaapp.domain.repository.CharacterRepository
import io.mockk.every
import io.mockk.mockk
import io.mockk.slot
import io.mockk.verify
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class GetCharactersUseCaseTest {

    private lateinit var useCase: GetCharactersUseCase
    private val repository: CharacterRepository = mockk(relaxed = true)

    @Before
    fun setup() {
        useCase = GetCharactersUseCase(repository)
    }

    @Test
    fun `invoke passes name and filters to repository and returns its flow`() = runTest {
        val name = "Rick"
        val filters = CharacterFilters(status = "Alive")
        val character = Character(
            id = 1,
            name = "Rick Sanchez",
            status = "Alive",
            species = "Human",
            type = "",
            gender = "Male",
            image = "",
            originName = "Earth",
            locationName = "Citadel of Ricks",
            episodes = listOf("S01E01")
        )
        val expectedPagingData = PagingData.from(listOf(character))
        every { repository.getCharactersPaged(name, filters) } returns flowOf(expectedPagingData)

        val result = useCase(name, filters).first()

        assertSame(expectedPagingData, result)
        verify(exactly = 1) { repository.getCharactersPaged(name, filters) }
    }

    @Test
    fun `invoke with default filters forwards default filters to repository`() = runTest {
        val name: String? = null
        val defaultFilters = CharacterFilters()
        every { repository.getCharactersPaged(name, any()) } returns flowOf(PagingData.empty())

        val result = useCase(name).first()

        val filtersSlot = slot<CharacterFilters>()
        verify(exactly = 1) { repository.getCharactersPaged(name, capture(filtersSlot)) }
        assertEquals(defaultFilters, filtersSlot.captured)
    }
}
