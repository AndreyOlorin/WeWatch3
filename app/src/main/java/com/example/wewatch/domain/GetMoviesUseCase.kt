package com.example.wewatch.domain

import com.example.wewatch.dataLayer.repository.MovieRepository
import com.example.wewatch.dataLayer.model.Movie
import kotlinx.coroutines.flow.first

class GetMoviesUseCase(private val movieRepository: MovieRepository) {

    suspend fun execute(): List<Movie> {
        return movieRepository.getAllMovies().first()
    }
}