package com.madrid.dexpro.data.mapper

import com.madrid.dexpro.data.remote.pokemonList.PokemonDto
import com.madrid.dexpro.data.remote.pokemonList.PokemonPageDto
import com.madrid.dexpro.domain.model.Pokemon

// Mapper de lista
fun PokemonDto.toDomain(): Pokemon {
    val id = url.trimEnd('/').substringAfterLast('/').toIntOrNull() ?: 0
    return Pokemon(
        id = id,
        name = name,
        imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$id.png"
    )
}

fun PokemonPageDto.toDomainList(): List<Pokemon> =
    results.map { it.toDomain() }