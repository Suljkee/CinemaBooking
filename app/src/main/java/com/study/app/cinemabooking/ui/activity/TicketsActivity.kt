package com.study.app.cinemabooking.ui.activity

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.study.app.cinemabooking.data.auth.UserPreference
import com.study.app.cinemabooking.data.seats.TicketManager
import com.study.app.cinemabooking.databinding.ActivityTicketsBinding
import com.study.app.cinemabooking.utils.SeatAdapter

class TicketsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTicketsBinding
    private lateinit var adapter: SeatAdapter
    private val seats = MutableList(48) { false }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTicketsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val cost = (400..1000).random()
        val movieTitle = intent.getStringExtra("MOVIE_TITLE") ?: ""
        val uid = UserPreference.getUser()

        adapter = SeatAdapter(seats) { position ->
            binding.seatText.text = "Вы выбрали место ${position+1}"
            binding.cost.text = "Стоимость: $cost"
            binding.bookingLayout.visibility = View.VISIBLE
            binding.bookingBtn.setOnClickListener {
                TicketManager.newTicket(uid.id, position+1, movieTitle, cost.toString() , this)
            }
        }




        binding.rv.layoutManager = GridLayoutManager(this, 6)
        binding.rv.adapter = adapter

        binding.filmName.text = "Фильм: $movieTitle"
        binding.date.text = "Дата: ${TicketManager.getTodayDate()}"
        binding.count.text = "Цена: ${cost}"
    }
}