package com.ucb.app.movie.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ucb.app.movie.domain.usecase.GetMovieByIdUseCase
import com.ucb.app.movie.domain.repository.MovieRepository
import com.ucb.app.movie.presentation.state.MovieDetailUiState
import com.ucb.app.movie.presentation.state.MovieEvent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MovieDetailViewModel(
    private val getMovieByIdUseCase: GetMovieByIdUseCase,
    private val repository: MovieRepository
) : ViewModel() {

    private val _state = MutableStateFlow(MovieDetailUiState())
    val state = _state.asStateFlow()

    fun loadMovie(id: String) {
        _state.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            val movie = getMovieByIdUseCase(id)
            if (movie != null) {
                _state.update { it.copy(movie = movie, isLoading = false) }
            } else {
                _state.update { it.copy(error = "Movie not found", isLoading = false) }
            }
        }
    }

    fun onEvent(event: MovieEvent) {
        when (event) {
            is MovieEvent.OnRatingChanged -> {
                handleRatingChange(event.movieId, event.rating)
            }
        }
    }

    private fun handleRatingChange(movieId: String, newRating: Int) {
        val currentMovie = _state.value.movie
        if (currentMovie?.id == movieId) {
            val finalRating = if (currentMovie.rating == newRating) 0 else newRating
            updateRating(movieId, finalRating)
        }
    }

    private fun updateRating(movieId: String, rating: Int) {
        viewModelScope.launch {
            repository.updateMovieRating(movieId, rating)
            _state.update { it.copy(movie = it.movie?.copy(rating = rating)) }
        }
    }
}
