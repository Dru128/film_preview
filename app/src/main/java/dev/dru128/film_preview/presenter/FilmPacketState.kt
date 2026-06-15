package dev.dru128.film_preview.presenter

import dev.dru128.film_preview.domain.api.FilmPacket

sealed interface FilmPacketState {
    data class Success(
        val filmPacket: FilmPacket,
    ): FilmPacketState

    object Loading: FilmPacketState
    data class Fail(
        val message: String,
    )
}