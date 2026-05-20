package com.study.app.cinemabooking.data.seats

interface TicketCallback {
    fun onResult(seats: HashMap<String, String?>)
}