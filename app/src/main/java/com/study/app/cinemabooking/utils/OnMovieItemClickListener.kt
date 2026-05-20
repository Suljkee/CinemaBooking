package com.study.app.cinemabooking.utils

import com.study.app.cinemabooking.data.models.Cinema
import com.study.app.cinemabooking.data.models.FavoriteMovie

interface OnMovieItemClickListener {
    fun onMovieItemClickListener(cinema : Cinema)
    fun onFavoriteMovieItemClickListener(cinema : FavoriteMovie)
}