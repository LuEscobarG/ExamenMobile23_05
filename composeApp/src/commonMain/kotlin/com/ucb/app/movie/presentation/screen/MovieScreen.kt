package com.ucb.app.movie.presentation.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ucb.app.movie.presentation.composable.CardMovie
import com.ucb.app.movie.presentation.state.MovieEvent
import com.ucb.app.movie.presentation.viewmodel.MovieViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MovieScreen(
    onMovieClick: (String) -> Unit,
    viewModel: MovieViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()
    
    if(state.isLoading) {
        CircularProgressIndicator()
    } else {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(state.list) { movie ->
                CardMovie(
                    model = movie,
                    onRatingChanged = { newRating ->
                        viewModel.onEvent(MovieEvent.OnRatingChanged(movie.id, newRating))
                    },
                    modifier = Modifier.clickable { onMovieClick(movie.id) }
                )
            }
        }
    }
}
