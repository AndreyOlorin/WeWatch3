package com.example.wewatch.dataLayer.api

import com.example.wewatch.dataLayer.model.SearchResponse
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

private const val TAG = "ClientAPI"
interface ClientAPI {
    @GET("/")
    suspend fun fetchResponse(@Query("apikey") api_key: String, @Query("s") s: String): SearchResponse

    companion object {
        fun create(): ClientAPI {
            return Retrofit.Builder()
                .baseUrl("https://www.omdbapi.com/")
                .addConverterFactory(MoshiConverterFactory.create())
                .build()
                .create(ClientAPI::class.java)
        }
    }
}