package com.study.app.cinemabooking.data.models

import com.google.gson.annotations.SerializedName

data class Cinema(
    @SerializedName("kinopoiskId") val id : Int,
    @SerializedName("imdbId") val imdbId : String?,
    @SerializedName("nameRu") val nameRu : String?,
    @SerializedName("nameEn") val nameEn : String?,
    @SerializedName("nameOriginal") val nameOriginal : String?,
    @SerializedName("country") val country: List<Countries>,
    @SerializedName("genres") val genres : List<GenresModel>,
    @SerializedName("ratingKinopoisk") val ratingKinopoisk : Double?,
    @SerializedName("ratingImdb") val ratingImdb : Double?,
    @SerializedName("year") val year : Int,
    @SerializedName("type") val type : String,
    @SerializedName("posterUrl") val posterUrl : String,
    @SerializedName("posterUrlPreview") val posterUrlPreview : String,
    @SerializedName("premiereRu") val premiereRu : String?
)
