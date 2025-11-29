package com.madrid.dexpro.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.madrid.dexpro.domain.model.Pokemon

@Composable
fun PokemonCard(
    pokemon: Pokemon,
    onClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        modifier = modifier.fillMaxWidth(),
        onClick = { onClick(pokemon.name) }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            PokemonImage(
                url = pokemon.imageUrl,
                modifier = Modifier
                    .size(72.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(Modifier.weight(1f)) {
                Text(
                    text = "${pokemon.id}. ${pokemon.name}",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}