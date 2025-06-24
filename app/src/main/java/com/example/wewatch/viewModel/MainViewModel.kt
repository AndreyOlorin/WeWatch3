package com.example.wewatch.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.wewatch.dataLayer.model.Movie
import com.example.wewatch.domain.AddMoviesUseCase
import com.example.wewatch.domain.DeleteMoviesUseCase
import com.example.wewatch.domain.GetMoviesUseCase
import kotlinx.coroutines.launch

class MainViewModel(
    application: Application,
    private val getMoviesUseCase: GetMoviesUseCase,
    private val deleteMoviesUseCase: DeleteMoviesUseCase,
    private val addMoviesUseCase: AddMoviesUseCase
) : AndroidViewModel(application) {

    private val _movies = MutableLiveData<List<Movie>>()
    val movies: LiveData<List<Movie>> = _movies

    private val selectedMovies = mutableSetOf<Movie>()

    fun loadMovies() {
        viewModelScope.launch {
            _movies.value = getMoviesUseCase.execute()
        }
    }

    fun addMovie(movie: Movie) {
        viewModelScope.launch {
            addMoviesUseCase.execute(movie)
            loadMovies()
        }
    }

    fun deleteMovies() {
        if (selectedMovies.isEmpty()) {
            return
        }
        viewModelScope.launch {
            deleteMoviesUseCase.execute(selectedMovies.toList())
            loadMovies()
        }
    }

    fun toggleMovieSelection(movie: Movie, isSelected: Boolean) {
        if (isSelected) {
            selectedMovies.add(movie)
        } else {
            selectedMovies.remove(movie)
        }
    }

    fun getSelectedMovies(): List<Movie> {
        return selectedMovies.toList()
    }

    fun areMoviesSelected(): Boolean {
        return selectedMovies.isNotEmpty()
    }
}