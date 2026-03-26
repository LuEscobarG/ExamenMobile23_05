package com.ucb.app.movie.presentation.state

import com.ucb.app.movie.domain.model.MovieModel

data class MovieDetailUiState(
    val isLoading: Boolean = false,
    val movie: MovieModel? = null,
    val error: String? = null
)
