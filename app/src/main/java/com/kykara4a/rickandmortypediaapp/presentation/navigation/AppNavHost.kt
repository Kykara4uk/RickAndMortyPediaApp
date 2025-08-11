package com.kykara4a.rickandmortypediaapp.presentation.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.kykara4a.rickandmortypediaapp.presentation.character.detail.CharacterDetailScreen
import com.kykara4a.rickandmortypediaapp.presentation.character.detail.CharacterDetailViewModel
import com.kykara4a.rickandmortypediaapp.presentation.character.list.CharacterListIntent
import com.kykara4a.rickandmortypediaapp.presentation.character.list.CharacterListScreen
import com.kykara4a.rickandmortypediaapp.presentation.character.list.CharacterListViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun AppNavHost(paddingValues: PaddingValues = PaddingValues(0.dp)) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.CharactersScreen,
        modifier = Modifier.padding(paddingValues)
    ) {
        composable<Screen.CharactersScreen> {
            val viewModel: CharacterListViewModel = koinViewModel()
            val state = viewModel.state.collectAsState().value
            CharacterListScreen(
                state,
                onIntent = { intent ->
                    if (intent is CharacterListIntent.Navigate)
                        navController.navigate(Screen.CharacterDetailsScreen(intent.character))
                    else
                        viewModel.onIntent(intent)
                },
            )
        }
        composable<Screen.CharacterDetailsScreen>(
            typeMap = Screen.CharacterDetailsScreen.typeMap
        ) { backStackEntry ->
            val viewModel: CharacterDetailViewModel = koinViewModel()
            val state = viewModel.state.collectAsState().value
            CharacterDetailScreen(character = state)
        }
    }
}