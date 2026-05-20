package com.study.app.cinemabooking.data.cinemaSearch

import com.study.app.cinemabooking.data.models.CinemaDetailModel
import com.study.app.cinemabooking.data.models.CinemaModel
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Path
import retrofit2.http.Query


interface SearchCinemaApi {
    @Headers(
        "X-API-KEY: d7c3cb46-d019-4a81-b3d0-08679c01d483",
        "Accept: application/json"
    )
    @GET("api/v2.2/films")
    fun getCinemaList(
        @Query("page") page: Int,
        @Query("type") type: String
    ): Call<CinemaModel>

    @Headers(
        "X-API-KEY: d7c3cb46-d019-4a81-b3d0-08679c01d483",
        "Accept: application/json"
    )
    @GET("api/v2.2/films/{id}")
    fun getCinemaInfo(
        @Path("id") id: Int
    ): Call<CinemaDetailModel>
}