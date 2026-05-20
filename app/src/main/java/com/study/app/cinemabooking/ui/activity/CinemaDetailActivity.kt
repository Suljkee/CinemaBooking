package com.study.app.cinemabooking.ui.activity

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.study.app.cinemabooking.R
import com.study.app.cinemabooking.data.models.CinemaDetailModel
import com.study.app.cinemabooking.databinding.ActivityCinemaDetailBinding
import com.study.app.cinemabooking.utils.CountryAdapter
import com.study.app.cinemabooking.utils.GenresAdapter

class CinemaDetailActivity : AppCompatActivity() {
    private lateinit var binding : ActivityCinemaDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCinemaDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.countryList.apply {
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        }

        binding.genresList.apply {
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        }

        val cinemaDetail = intent.getParcelableExtra<CinemaDetailModel>("CINEMA_DETAIL")

        cinemaDetail?.let {
            Glide.with(this).load(it.coverUrl).into(binding.image)
            binding.ruName.text = it.nameRu
            binding.enName.text = it.nameEn
            binding.year.text = it.year.toString()
            binding.countryList.adapter = CountryAdapter(it.countries)
            binding.genresList.adapter = GenresAdapter(it.genres)
            binding.rating.text = "Рейтинг Kinopoisk: ${it.ratingKinopoisk}"
            binding.desc.text = it.description
        }

        binding.goNext.setOnClickListener {
            cinemaDetail?.let {
                val intent = Intent(this, TicketsActivity::class.java)
                intent.putExtra("MOVIE_TITLE", it.nameRu)
                startActivity(intent)
            }
        }
    }
}