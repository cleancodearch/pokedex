package com.madrid.dexpro.domain.usecase

import com.madrid.dexpro.domain.repository.PokemonRepository
import javax.inject.Inject

class GetPokemonPageUseCase @Inject constructor(
    private val repository: PokemonRepository
) {
    suspend operator fun invoke(page: Int, pageSize: Int) =
        repository.getPokemonPage(page, pageSize)
}
