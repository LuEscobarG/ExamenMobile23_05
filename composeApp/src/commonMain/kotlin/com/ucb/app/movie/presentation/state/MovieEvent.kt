package com.ucb.app.movie.presentation.state

sealed interface MovieEvent {
    data class OnRatingChanged(val movieId: String, val rating: Int) : MovieEvent
}
