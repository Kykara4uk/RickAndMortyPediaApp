package com.kykara4a.rickandmortypediaapp.presentation.character.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight.Companion.SemiBold
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kykara4a.rickandmortypediaapp.domain.model.CharacterFilters


@Composable
fun CharacterFilterSheet(
    current: CharacterFilters,
    onApply: (CharacterFilters) -> Unit,
    onCancel: () -> Unit
) {
    val statusOptions = listOf(null, "Alive", "Dead", "unknown")
    val speciesOptions = listOf(
        null,
        "Human",
        "Alien",
        "Humanoid",
        "Poopybutthole",
        "Mythological Creature",
        "Animal",
        "Robot",
        "Cronenberg",
        "Disease",
        "unknown"
    )
    val genderOptions = listOf(null, "Female", "Male", "Genderless", "unknown")
    var selectedStatus by remember { mutableStateOf(current.status) }
    var selectedSpecies by remember { mutableStateOf(current.species) }
    var selectedGender by remember { mutableStateOf(current.gender) }

    Column(
        Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        Text("Filters", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))

        Text("Status", fontWeight = SemiBold)
        FlowRow {
            statusOptions.forEach { option ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clickable { selectedStatus = option }
                ) {
                    RadioButton(
                        selected = selectedStatus == option,
                        onClick = { selectedStatus = option }
                    )
                    Text(option?.replaceFirstChar { it.uppercase() } ?: "Any")
                }
            }
        }

        Spacer(Modifier.height(12.dp))
        Text("Species", fontWeight = SemiBold)
        FlowRow {
            speciesOptions.forEach { option ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clickable { selectedSpecies = option }
                ) {
                    RadioButton(
                        selected = selectedSpecies == option,
                        onClick = { selectedSpecies = option }
                    )
                    Text(option ?: "Any")
                }
            }
        }

        Spacer(Modifier.height(12.dp))
        Text("Gender", fontWeight = SemiBold)
        FlowRow {
            genderOptions.forEach { option ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clickable { selectedGender = option }
                ) {
                    RadioButton(
                        selected = selectedGender == option,
                        onClick = { selectedGender = option }
                    )
                    Text(option?.replaceFirstChar { it.uppercase() } ?: "Any")
                }
            }
        }

        Spacer(Modifier.height(20.dp))
        Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
            TextButton(onClick = onCancel) { Text("Cancel") }
            Spacer(Modifier.width(8.dp))
            Button(onClick = {
                onApply(
                    CharacterFilters(
                        status = selectedStatus,
                        species = selectedSpecies,
                        gender = selectedGender
                    )
                )
            }) {
                Text("Apply")
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 400)
@Composable
fun CharacterFilterSheetPreview() {
    CharacterFilterSheet(
        current = CharacterFilters(
            status = null,
            species = null,
            gender = null
        ),
        onApply = {},
        onCancel = {}
    )
}
