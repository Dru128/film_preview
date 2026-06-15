package dev.dru128.film_preview.data

import dev.dru128.film_preview.domain.FilmRepository
import dev.dru128.film_preview.domain.api.FilmPacket
import retrofit2.Retrofit

class KinopoiskRepository(
    private val apiClient: KinopoiskApi,
): FilmRepository {
    override suspend fun loadNextFilmPacket(): FilmPacket {
        val res = apiClient.nextFilms(
            apiKey = "T2YQTNA-SD0489Q-K0PB7G7-T7Y8DYF",
            filmName = "Человек паук",
        )

        val body = res.body()

        return body!!
    }
}