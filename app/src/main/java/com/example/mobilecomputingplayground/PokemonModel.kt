package com.example.mobilecomputingplayground

import com.google.gson.Gson
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response

class PokemonModel {

  fun requestPokemon(name: String): Pokemon {
    val getRequest =
      Request.Builder().url("http://pokeapi.co/api/v2/pokemon/$name").build()
    val response: Response = okHttpClient.newCall(getRequest).execute()
    val responseBodyAsString: String = response.body!!.string()

    return gson.fromJson(
      responseBodyAsString,
      Pokemon::class.java
    )
  }

  companion object {
    val okHttpClient = OkHttpClient()
    val gson = Gson()
  }

}

data class Pokemon(
  val name: String,
  val size: Int,
  val weight: Int,
)
