package com.madrid.dexpro.domain.repository

import com.madrid.dexpro.domain.model.Pokemon
import com.madrid.dexpro.domain.model.PokemonDetail

interface PokemonRepository {
    suspend fun getPokemonPage(offset: Int, limit: Int): List<Pokemon>
    suspend fun getPokemonDetail(name: String): PokemonDetail
}
