package com.study.app.cinemabooking.data.models

data class FavoriteMovie(
    val id: Long = 0,
    val name: String = "",
    val year: Int = 0,
    val rating: Double = 0.0,
    val posterUrl: String = ""
)
