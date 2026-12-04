package com.example.mobilecomputingplayground

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class PokemonViewModel : ViewModel() {

  private val model = PokemonModel()

  var weight by mutableIntStateOf(0)
  var size by mutableIntStateOf(0)
  var name by mutableStateOf("")

  fun requestPokemon() {
    viewModelScope.launch(Dispatchers.IO) {
      val pokemon = model.requestPokemon("torchic")
      weight = pokemon.weight
      size = pokemon.size
      name = pokemon.name
    }
  }

}
