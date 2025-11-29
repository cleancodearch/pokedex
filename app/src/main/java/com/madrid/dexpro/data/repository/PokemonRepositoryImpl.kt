package com.madrid.dexpro.data.repository

import com.madrid.dexpro.data.mapper.toDomain
import com.madrid.dexpro.data.mapper.toDomainList
import com.madrid.dexpro.data.remote.PokeApi
import com.madrid.dexpro.domain.model.Pokemon
import com.madrid.dexpro.domain.model.PokemonDetail
import com.madrid.dexpro.domain.repository.PokemonRepository
import javax.inject.Inject

class PokemonRepositoryImpl @Inject constructor(
    private val api: PokeApi
) : PokemonRepository {

    override suspend fun getPokemonPage(offset: Int, limit: Int): List<Pokemon> {
        val dto = api.getPokemonPage(offset, limit)
        return dto.toDomainList()
    }

    override suspend fun getPokemonDetail(name: String): PokemonDetail {
        val dto = api.getPokemonDetail(name)
        return dto.toDomain()
    }
}
