package dev.dru128.film_preview.presenter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.dru128.film_preview.data.KinopoiskRepository
import dev.dru128.film_preview.data.RetrofitProvider
import dev.dru128.film_preview.domain.api.Film
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FilmPreviewViewModel: ViewModel() {
    private val filmRepository = KinopoiskRepository(
        apiClient = RetrofitProvider.kinopoiskApi
    )

    private val _filmList = MutableStateFlow<FilmPacketState>(
        FilmPacketState.Loading
    )
    val filmList: StateFlow<FilmPacketState> = _filmList

    private var _selectedFilmState = MutableStateFlow<SelectedFilmState>(SelectedFilmState.Unselected)
    val selectedFilmState = _selectedFilmState

    fun loadNextFilmPacket() {
        viewModelScope.launch {
            val nextFilmPacket = filmRepository.loadNextFilmPacket()
            _filmList.value = FilmPacketState.Success(nextFilmPacket)
        }
    }

    fun selectFilm(film: Film) {
        _selectedFilmState.value = SelectedFilmState.Selected(film)
    }
}