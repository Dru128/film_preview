package dev.dru128.film_preview.presenter

import dev.dru128.film_preview.domain.api.Film

sealed interface SelectedFilmState {
    data class Selected(val film: Film): SelectedFilmState
    object Unselected: SelectedFilmState
}