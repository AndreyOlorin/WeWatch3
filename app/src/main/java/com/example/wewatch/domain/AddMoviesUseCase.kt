package com.example.wewatch.domain

import com.example.wewatch.dataLayer.model.Movie
import com.example.wewatch.dataLayer.repository.MovieRepository

class AddMoviesUseCase(private val movieRepository: MovieRepository) {

    suspend fun execute(movie: Movie) {
        movieRepository.insertMovie(movie)
    }
}