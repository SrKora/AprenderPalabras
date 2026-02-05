package com.example.aprenderpalabras.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

private const val URL_API = "https://rae-api.com/api/"
private val retrofit = Retrofit.Builder()
    .baseUrl(URL_API)
    .addConverterFactory(GsonConverterFactory.create())
    .build()

interface RandomWordApiService {
    @GET("random")
    suspend fun getRandomWord(): RandomWordData

    @GET("words/{word}")
    suspend fun getFullWordDetails(@Path("word") word: String): WordData
}
object RandomWordApi {
    val retrofitService : RandomWordApiService by lazy {
        retrofit.create(RandomWordApiService::class.java)
    }
}