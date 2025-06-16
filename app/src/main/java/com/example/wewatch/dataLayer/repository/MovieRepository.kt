package com.example.wewatch.dataLayer.repository

import com.example.wewatch.dataLayer.model.Movie
import com.example.wewatch.dataLayer.model.DAO
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class MovieRepository(private val movieDao: DAO) {
    suspend fun insertMovie(movie: Movie) {
        withContext(Dispatchers.IO) {
            movieDao.insert(movie)
        }
    }
    fun getAllMovies(): Flow<List<Movie>> {
        return movieDao.getAll()
    }
    suspend fun deleteMovies(movies: List<Movie>) {
        movies.forEach { movie ->
            movieDao.delete(movie)
        }
    }
}