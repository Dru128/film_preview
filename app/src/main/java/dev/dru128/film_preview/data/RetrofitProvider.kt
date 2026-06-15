package dev.dru128.film_preview.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

object RetrofitProvider {
    const val BASE_URL = "https://api.poiskkino.dev/"

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val kinopoiskApi = retrofit.create<KinopoiskApi>()
}