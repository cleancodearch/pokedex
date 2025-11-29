package com.madrid.dexpro.ui.list

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.madrid.dexpro.di.Clock
import com.madrid.dexpro.domain.model.Pokemon
import com.madrid.dexpro.domain.usecase.GetPokemonPageUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonListViewModel @Inject constructor(
    private val getPokemonPage: GetPokemonPageUseCase,
    private val clock: Clock
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<List<Pokemon>>>(UiState.Loading)
    val state: StateFlow<UiState<List<Pokemon>>> = _state.asStateFlow()

    init { reload() }

    fun reload() {
        Log.d("INIT-CALL", clock.nowMillis().toString())
        viewModelScope.launch {
            _state.value = UiState.Loading
            _state.value = try {
                Log.d("FINISH-CALL", clock.nowMillis().toString())
                val data = getPokemonPage(page = 0, pageSize = 30)
                UiState.Success(data)
            } catch (e: Exception) {
                Log.d("FINISH-CALL-ERROR", clock.nowMillis().toString())
                UiState.Error(e.message ?: "Error de red")
            }
        }
    }
}
