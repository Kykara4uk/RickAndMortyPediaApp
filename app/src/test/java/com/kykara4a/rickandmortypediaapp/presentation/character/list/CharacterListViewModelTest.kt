// File: app/src/test/java/com/kykara4a/rickandmortypediaapp/presentation/character/list/CharacterListViewModelTest.kt
package com.kykara4a.rickandmortypediaapp.presentation.character.list

import app.cash.turbine.test
import com.kykara4a.rickandmortypediaapp.domain.model.Character
import com.kykara4a.rickandmortypediaapp.domain.model.CharacterFilters
import com.kykara4a.rickandmortypediaapp.domain.usecase.GetCharactersUseCase
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Test
import androidx.paging.PagingData

@OptIn(ExperimentalCoroutinesApi::class)
class CharacterListViewModelTest {

    private val getCharactersUseCase = mockk<GetCharactersUseCase>(relaxed = true)
    private val viewModel = CharacterListViewModel(getCharactersUseCase)

    @Test
    fun `onIntent Load triggers loading and emits items`() = runTest {
        val dummyCharacter = Character(
            id = 1, name = "Rick", status = "Alive", species = "Human", type = "",
            gender = "Male", image = "", originName = "Earth", locationName = "", episodes = listOf()
        )
        every { getCharactersUseCase(any(), any()) } returns flowOf(PagingData.from(listOf(dummyCharacter)))
        viewModel.onIntent(CharacterListIntent.Load)

        viewModel.state.test {
            val state = awaitItem()
            assert(!state.isLoading)
            assert(state.characters != null)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `onIntent Search sets search state and triggers new data`() = runTest {
        every { getCharactersUseCase("Rick", any()) } returns flowOf(PagingData.empty())
        viewModel.onIntent(CharacterListIntent.Search("Rick"))
        viewModel.state.test {
            assert(awaitItem().search == "Rick")
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `onIntent Filter sets filter state and triggers new data`() = runTest {
        val filters = CharacterFilters(status = "Alive")
        every { getCharactersUseCase(null, filters) } returns flowOf(PagingData.empty())
        viewModel.onIntent(CharacterListIntent.Filter(filters))
        viewModel.state.test {
            assert(awaitItem().filters == filters)
            cancelAndIgnoreRemainingEvents()
        }
    }
}
