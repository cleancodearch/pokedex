package com.madrid.dexpro.data.mapper

import com.madrid.dexpro.data.remote.pokemonDetail.PokemonResponse
import com.madrid.dexpro.domain.model.PokemonDetail

// Mapper de detalle
fun PokemonResponse.toDomain(): PokemonDetail {
    val imageUrl = sprites.frontDefault ?: ""
    return PokemonDetail(
        id = id,
        name = name,
        //baseExperience = baseExperience,
        height = height,
        weight = weight,
        imageUrl = imageUrl,
        //abilities = abilities.map { it.ability.name },
        //stats = stats.map { it.stat.name to it.base_stat },
        types = types.map { it.type.name }
    )
}