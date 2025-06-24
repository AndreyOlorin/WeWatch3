package com.example.wewatch.domain

import com.example.wewatch.dataLayer.model.Movie
import com.example.wewatch.dataLayer.repository.MovieRepository

class DeleteMoviesUseCase(private val movieRepository: MovieRepository) {

    suspend fun execute(movies: List<Movie>) {
        movieRepository.deleteMovies(movies)
    }
}