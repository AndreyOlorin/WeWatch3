package com.example.wewatch.viewModel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.wewatch.domain.SearchUseCase
import com.example.wewatch.dataLayer.repository.MovieRepositoryImpl
import com.example.wewatch.dataLayer.api.ClientAPI
import com.example.wewatch.dataLayer.model.MovieDB

class SearchViewModelFactory(
    private val application: Application,
    private val searchUseCase: SearchUseCase? = null
) : ViewModelProvider.NewInstanceFactory() {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(SearchViewModel::class.java)) {

            val useCase = searchUseCase ?: run {
                val movieDb = MovieDB.getDb(application)
                val dao = movieDb.getDao()
                val repository = MovieRepositoryImpl(ClientAPI.create(), dao)

                SearchUseCase(repository)
            }

            SearchViewModel(application, useCase) as T
        } else {
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}


