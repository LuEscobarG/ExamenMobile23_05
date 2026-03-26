package com.ucb.app.movie.domain.model

data class MovieModel(
    val id: String,
    val description: String,
    val title: String,
    val pathUrl: String,
    val rating: Int = 0
)
