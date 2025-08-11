package com.kykara4a.rickandmortypediaapp.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.kykara4a.rickandmortypediaapp.presentation.navigation.AppNavHost
import com.kykara4a.rickandmortypediaapp.presentation.theme.RickAndMortyPediaAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RickAndMortyPediaAppTheme(
                darkTheme = false,
                dynamicColor = false
            ) {
                Scaffold { paddingValues ->
                    AppNavHost(paddingValues)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppPreview() {
    RickAndMortyPediaAppTheme {
        AppNavHost()
    }
}