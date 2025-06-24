package com.example.wewatch.viewModel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.wewatch.domain.AddMoviesUseCase
import com.example.wewatch.domain.DeleteMoviesUseCase
import com.example.wewatch.domain.GetMoviesUseCase

class MainViewModelFactory(
    private val application: Application,
    private val getMoviesUseCase: GetMoviesUseCase,
    private val deleteMoviesUseCase: DeleteMoviesUseCase,
    private val addMoviesUseCase: AddMoviesUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MainViewModel(application, getMoviesUseCase, deleteMoviesUseCase, addMoviesUseCase) as T
    }
}