package com.example.wewatch.domain

import com.example.wewatch.dataLayer.model.Item

class SearchUseCase(private val movieRepository: MovieRepository) {

    suspend fun execute(apiKey: String, query: String): List<Item>? {
        return movieRepository.fetchMovies(apiKey, query)
    }
}