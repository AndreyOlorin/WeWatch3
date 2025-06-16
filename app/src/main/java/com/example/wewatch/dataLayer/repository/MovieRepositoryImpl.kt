package com.example.wewatch.dataLayer.repository

import com.example.wewatch.dataLayer.api.ClientAPI
import com.example.wewatch.dataLayer.model.DAO
import com.example.wewatch.dataLayer.model.Item
import com.example.wewatch.dataLayer.model.Movie
import com.example.wewatch.domain.MovieRepository
import kotlinx.coroutines.flow.Flow

class MovieRepositoryImpl(private val api: ClientAPI, private val dao: DAO) : MovieRepository {
    override suspend fun fetchMovies(apiKey: String, query: String): List<Item>? {
        val response = api.fetchResponse(apiKey, query)
        return response.items
    }

    override suspend fun getAllMovies(): Flow<List<Movie>> {
        return dao.getAll()
    }

    override suspend fun deleteMovies(movies: List<Movie>) {
        movies.forEach { dao.delete(it) }
    }
}