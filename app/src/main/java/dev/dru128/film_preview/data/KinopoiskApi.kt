package dev.dru128.film_preview.data

import dev.dru128.film_preview.domain.api.FilmPacket
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface KinopoiskApi {
    @GET("/v1.4/movie/search")
    suspend fun nextFilms(
        @Header("X-API-KEY") apiKey: String,
        @Query("query") filmName: String,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 10,
    ): Response<FilmPacket>
}