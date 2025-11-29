package com.madrid.dexpro.data.remote.pokemonDetail

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PokemonResponse(
    val id: Int,
    val name: String,
    @SerialName("base_experience") val baseExperience: Int,
    val height: Int,
    val weight: Int,
    val abilities: List<AbilityResponse>,
    val stats: List<StatResponse>,
    val types: List<TypeResponse>,
    val sprites: SpritesResponse
)

@Serializable
data class SpritesResponse(
    @SerialName("front_default") val frontDefault: String?,
    @SerialName("back_default") val backDefault: String?
)

@Serializable
data class AbilityResponse(
    val ability: NamedApiResource
)

@Serializable
data class StatResponse(
    val base_stat: Int,
    val stat: NamedApiResource
)

@Serializable
data class TypeResponse(
    val slot: Int,
    val type: NamedApiResource
)

@Serializable
data class NamedApiResource(
    val name: String,
    val url: String
)
