package com.example.wewatch.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.wewatch.domain.AddMovieUseCase
import kotlinx.coroutines.launch

class AddViewModel(
    application: Application,
    private val addMovieUseCase: AddMovieUseCase
) : AndroidViewModel(application) {

    val title = MutableLiveData<String>()
    val releaseDate = MutableLiveData<String>()
    val moviePosterPath = MutableLiveData<String>()

    fun addMovie(title: String, releaseDate: String, posterPath: String) {
        viewModelScope.launch {
            addMovieUseCase.execute(title, releaseDate, posterPath)
        }
    }
}