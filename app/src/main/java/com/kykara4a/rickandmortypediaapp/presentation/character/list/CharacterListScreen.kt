package com.kykara4a.rickandmortypediaapp.presentation.character.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.collectAsLazyPagingItems
import com.kykara4a.rickandmortypediaapp.domain.model.Character
import com.kykara4a.rickandmortypediaapp.domain.model.CharacterFilters
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterListScreen(
    state: CharacterListState,
    onIntent: (CharacterListIntent) -> Unit
) {
    val pagingItems = state.characters?.collectAsLazyPagingItems()
    val sheetState = rememberModalBottomSheetState()
    val coroutineScope = rememberCoroutineScope()
    var showFilterSheet by remember { mutableStateOf(false) }

    Column(modifier = Modifier
        .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp, start = 16.dp, end = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = state.search,
                onValueChange =  { onIntent(CharacterListIntent.Search(it)) },
                modifier = Modifier.weight(1f),
                label = { Text("Search") }
            )
            IconButton(
                onClick = { showFilterSheet = true },
                modifier = Modifier.align(Alignment.CenterVertically)
            ) {
                Icon(Icons.Default.FilterList , contentDescription = "Filter")
            }
        }
        when {
            pagingItems?.loadState?.refresh is LoadState.Loading -> CircularProgressIndicator()
            state.error != null -> Text("Error: ${state.error}")
            pagingItems == null || pagingItems.itemCount == 0 -> Text("No characters found.")
            else -> LazyColumn(modifier = Modifier.weight(1f)) {
                items(pagingItems.itemCount) { idx ->
                    val character = pagingItems[idx]
                    if (character != null) {
                        CharacterListItem(character) {
                            onIntent(CharacterListIntent.Navigate(character))
                        }
                    }
                }
            }
        }
    }

    if (showFilterSheet) {
        ModalBottomSheet(
            onDismissRequest = { showFilterSheet = false },
            sheetState = sheetState
        ) {
            CharacterFilterSheet(
                current = state.filters,
                onApply = { filters ->
                    onIntent(CharacterListIntent.Filter(filters))
                    coroutineScope.launch { sheetState.hide() }
                    showFilterSheet = false
                },
                onCancel = {
                    coroutineScope.launch { sheetState.hide() }
                    showFilterSheet = false
                }
            )
        }
    }

}

@Preview(showBackground = true, widthDp = 400)
@Composable
fun CharacterListScreenPreview() {
    // Example character
    val exampleCharacter = Character(
        id = 1,
        name = "Rick Sanchez",
        image = "https://rickandmortyapi.com/api/character/avatar/1.jpeg",
        status = "Alive",
        species = "Human",
        type = "",
        gender = "Male",
        originName = "Earth (C-137)",
        locationName = "Earth",
        episodes = listOf("S01E01", "S01E02")
    )

    // Provide a PagingData Flow with one character just for preview purposes
    val previewCharactersFlow = flowOf(PagingData.from(listOf(exampleCharacter)))

    CharacterListScreen(
        state = CharacterListState(
            isLoading = false,
            error = null,
            characters = previewCharactersFlow,
            search = "",
            filters = CharacterFilters()
        ),
        onIntent = {}
    )
}