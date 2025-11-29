package com.madrid.dexpro.domain.usecase

import com.madrid.dexpro.domain.model.PokemonDetail
import com.madrid.dexpro.domain.repository.PokemonRepository
import javax.inject.Inject

class GetPokemonDetailUseCase @Inject constructor(
    private val repository: PokemonRepository
) {
    suspend operator fun invoke(name: String): PokemonDetail {
        return repository.getPokemonDetail(name)
    }
}