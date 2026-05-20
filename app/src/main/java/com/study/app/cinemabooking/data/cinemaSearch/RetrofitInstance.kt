package com.study.app.cinemabooking.data.cinemaSearch

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

private const val BASE_URL = "https://kinopoiskapiunofficial.tech/"

object RetrofitInstance {
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val retrofitClient: SearchCinemaApi = retrofit.create(SearchCinemaApi::class.java)
}