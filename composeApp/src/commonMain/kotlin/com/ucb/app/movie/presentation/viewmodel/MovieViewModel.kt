package com.ucb.app.movie.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ucb.app.movie.domain.usecase.GetMoviesUseCase
import com.ucb.app.movie.presentation.state.MovieEvent
import com.ucb.app.movie.presentation.state.MovieUiState
import com.ucb.app.movie.domain.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MovieViewModel(
    private val moviesUseCase: GetMoviesUseCase,
    private val repository: MovieRepository
): ViewModel() {
    private val _state = MutableStateFlow(MovieUiState())
    val state = _state.asStateFlow()

    init {
        load()
    }

    fun onEvent(event: MovieEvent) {
        when (event) {
            is MovieEvent.OnRatingChanged -> {
                handleRatingChange(event.movieId, event.rating)
            }
        }
    }

    private fun handleRatingChange(movieId: String, newRating: Int) {
        val currentMovie = _state.value.list.find { it.id == movieId }
        val finalRating = if (currentMovie?.rating == newRating) 0 else newRating
        
        updateRating(movieId, finalRating)
    }

    private fun updateRating(movieId: String, rating: Int) {
        viewModelScope.launch {
            repository.updateMovieRating(movieId, rating)
            
            _state.update { currentState ->
                currentState.copy(
                    list = currentState.list.map { movie ->
                        if (movie.id == movieId) {
                            movie.copy(rating = rating)
                        } else {
                            movie
                        }
                    }
                )
            }
        }
    }

    fun load() {
        _state.update {
            it.copy(isLoading = true)
        }
        viewModelScope.launch {
           val list = moviesUseCase.invoke()
            _state.update {
                it.copy(list = list, isLoading = false)
            }
        }
    }
}
