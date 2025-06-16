package com.example.wewatch.domain

import com.example.wewatch.dataLayer.model.Item
import com.example.wewatch.dataLayer.model.Movie
import kotlinx.coroutines.flow.Flow

interface MovieRepository {
    suspend fun fetchMovies(apiKey: String, query: String): List<Item>?
    suspend fun getAllMovies(): Flow<List<Movie>>
    suspend fun deleteMovies(movies: List<Movie>)
}