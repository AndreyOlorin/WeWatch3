package com.example.wewatch.viewModel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.wewatch.domain.AddMovieUseCase

class AddViewModelFactory(
    private val application: Application
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val addMovieUseCase = AddMovieUseCase(application)
        return AddViewModel(application, addMovieUseCase) as T
    }
}