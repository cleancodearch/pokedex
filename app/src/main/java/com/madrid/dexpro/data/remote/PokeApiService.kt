package com.madrid.dexpro.data.remote

import com.madrid.dexpro.data.remote.pokemonDetail.PokemonResponse
import com.madrid.dexpro.data.remote.pokemonList.PokemonPageDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokeApi {

    // Lista de Pokémon
    @GET("pokemon")
    suspend fun getPokemonPage(
        @Query("offset") offset: Int,
        @Query("limit") limit: Int
    ): PokemonPageDto

    // Detalle de un Pokémon (por id o name)
    @GET("pokemon/{name}")
    suspend fun getPokemonDetail(@Path("name") name: String): PokemonResponse
}
