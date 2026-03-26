package com.ucb.app.movie.data.repository

import com.ucb.app.movie.data.datasource.MovieRemoteDatasource
import com.ucb.app.movie.data.mapper.toModel
import com.ucb.app.movie.domain.model.MovieModel
import com.ucb.app.movie.domain.repository.MovieRepository

class MovieRepositoryImpl(
    private val remote: MovieRemoteDatasource
): MovieRepository {
    
    private val localRatings = mutableMapOf<String, Int>()
    private var cachedMovies = listOf<MovieModel>()

    override suspend fun getMovies(): List<MovieModel> {
        val response = remote.getList()
        cachedMovies = response.map { dto -> 
            val model = dto.toModel()
            model.copy(rating = localRatings[model.id] ?: 0)
        }
        return cachedMovies
    }

    override suspend fun getMovieById(id: String): MovieModel? {
        // Buscamos en el caché o volvemos a cargar si es necesario
        if (cachedMovies.isEmpty()) getMovies()
        return cachedMovies.find { it.id == id }
    }

    override suspend fun updateMovieRating(movieId: String, rating: Int) {
        localRatings[movieId] = rating
        // Actualizamos el caché si existe
        cachedMovies = cachedMovies.map { 
            if (it.id == movieId) it.copy(rating = rating) else it 
        }
    }
}
