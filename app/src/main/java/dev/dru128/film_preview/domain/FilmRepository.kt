package dev.dru128.film_preview.domain

import dev.dru128.film_preview.domain.api.FilmPacket

interface FilmRepository {
    suspend fun loadNextFilmPacket(): FilmPacket
}