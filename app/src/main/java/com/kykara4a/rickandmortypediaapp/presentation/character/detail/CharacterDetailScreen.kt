package com.kykara4a.rickandmortypediaapp.presentation.character.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.kykara4a.rickandmortypediaapp.domain.model.Character

@Composable
fun CharacterDetailScreen(
    character: Character
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AsyncImage(
            model = character.image,
            contentDescription = "Image of ${character.name}",
            modifier = Modifier
                .size(140.dp)
                .clip(CircleShape)
        )
        Spacer(Modifier.height(16.dp))
        Text(
            text = character.name,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "${character.status} • ${character.species} • ${character.gender}",
            style = MaterialTheme.typography.titleMedium
        )
        if (character.type.isNotBlank()) {
            Text(
                text = "Type: ${character.type}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
        if (!character.originName.isNullOrBlank()) {
            Text(
                text = "Origin: ${character.originName}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
        if (!character.locationName.isNullOrBlank()) {
            Text(
                text = "Location: ${character.locationName}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}