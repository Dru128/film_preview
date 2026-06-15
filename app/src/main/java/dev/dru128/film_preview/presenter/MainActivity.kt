package dev.dru128.film_preview.presenter

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.Card
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.Surface
import androidx.tv.material3.Text
import dev.dru128.film_preview.domain.api.Film
import dev.dru128.film_preview.ui.theme.Film_previewTheme

class MainActivity : ComponentActivity() {
    val viewModel: FilmPreviewViewModel by viewModels()

    @OptIn(ExperimentalTvMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel.loadNextFilmPacket()
        setContent {
            Film_previewTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = RectangleShape
                ) {
                    MainScreen(viewModel)
                }
            }
        }
    }
}


@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun MainScreen(viewModel: FilmPreviewViewModel) {
    val selectedFilmState = viewModel.selectedFilmState.collectAsState()

    when (val selectedFilm = selectedFilmState.value) {
        is SelectedFilmState.Unselected -> {
            FilmListScreen(viewModel)
        }
        is SelectedFilmState.Selected -> {
            DetailsScreen(selectedFilm.film)
        }
    }
}

@Composable
fun DetailsScreen(film: Film) {
    Text("Film name: ${film.name}")
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun FilmListScreen(viewModel: FilmPreviewViewModel) {
    val filmsState = viewModel.filmList.collectAsState()

    when (val films = filmsState.value) {
        is FilmPacketState.Success -> {
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                FilmList(
                    films = films.filmPacket.docs,
                    onFilmSelected = { selectedFilm ->
                        viewModel.selectFilm(selectedFilm)
                    }
                )
            }
        }
        is FilmPacketState.Loading -> {
            CircularProgressIndicator()
        }
        is FilmPacketState.Fail -> {
            Text(
                text = films.message
            )
        }
    }
}


@Composable
fun FilmList(
    films: List<Film>,
    onFilmSelected: (Film) -> Unit = {},
) {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.7f)
            .background(Color.Red)
            .padding(horizontal = 64.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items(films) { film ->
            FilmCard(
                film = film,
                onClick = {
                    onFilmSelected.invoke(film)
                }
            )
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
private fun FilmCard(
    film: Film,
    onClick: () -> Unit = {},
) {
    Card(
        modifier = Modifier
            .width(240.dp)
            .fillMaxHeight()
            .background(Color.Blue),
        onClick = onClick,
    ) {
        Text(
            text = film.name,
            fontSize = 30.sp
        )
//        Image(
//
//        )
    }
}