package dev.dru128.film_preview.domain.api

data class FilmPacket(
    val docs: List<Film>,
    val total: Long,
    val page: Long,
    val pages: Long,
)

data class Film(
    val id: Long,
    val name: String,
    val year: Long?,
    val description: String?,
    val shortDescription: String?,
    val type: String?,
    val isSeries: Boolean?,
    val movieLength: Long?,
    val ageRating: Long?,
    val poster: Poster?,
    val rating: Rating?,
    val genres: List<Genre> = emptyList(),
)

data class Poster(
    val url: String?,
    val previewUrl: String?,
)

data class Rating(
    val kp: Double?,
)

data class Genre(
    val name: String,
)