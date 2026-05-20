package com.study.app.cinemabooking.data.models

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class CinemaDetailModel(
    @SerializedName("kinopoiskId") val id: Int,
    @SerializedName("kinopoiskHDId") val hdId: String?,
    @SerializedName("imdbId") val imdbId: String?,
    @SerializedName("nameRu") val nameRu: String?,
    @SerializedName("nameEn") val nameEn: String?,
    @SerializedName("nameOriginal") val nameOriginal: String?,
    @SerializedName("posterUrl") val posterUrl: String?,
    @SerializedName("posterUrlPreview") val posterUrlPreview: String?,
    @SerializedName("coverUrl") val coverUrl: String?,
    @SerializedName("logoUrl") val logoUrl: String?,
    @SerializedName("reviewsCount") val reviewsCount: Int?,
    @SerializedName("ratingGoodReview") val ratingGoodReview: Double?,
    @SerializedName("ratingGoodReviewVoteCount") val ratingGoodReviewVoteCount: Int?,
    @SerializedName("ratingKinopoisk") val ratingKinopoisk: Double?,
    @SerializedName("ratingKinopoiskVoteCount") val ratingKinopoiskVoteCount: Int?,
    @SerializedName("ratingImdb") val ratingImdb: Double?,
    @SerializedName("ratingImdbVoteCount") val ratingImdbVoteCount: Int?,
    @SerializedName("webUrl") val webUrl: String?,
    @SerializedName("year") val year: Int?,
    @SerializedName("filmLength") val filmLength: Int?,
    @SerializedName("slogan") val slogan: String?,
    @SerializedName("description") val description: String?,
    @SerializedName("shortDescription") val shortDescription: String?,
    @SerializedName("type") val type: String?,
    @SerializedName("ratingAgeLimits") val ratingAgeLimits: String?,
    @SerializedName("countries") val countries: List<Countries>,
    @SerializedName("genres") val genres: List<GenresModel>,
    @SerializedName("startYear") val startYear: Int?,
    @SerializedName("endYear") val endYear: Int?,
    @SerializedName("serial") val serial: Boolean?,
    @SerializedName("shortFilm") val shortFilm: Boolean?,
    @SerializedName("completed") val completed: Boolean?
): Parcelable

