package com.study.app.cinemabooking.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import androidx.recyclerview.widget.GridLayoutManager
import com.study.app.cinemabooking.data.models.Cinema
import com.study.app.cinemabooking.data.models.CinemaModel
import com.study.app.cinemabooking.data.cinemaSearch.RetrofitInstance
import com.study.app.cinemabooking.data.models.CinemaDetailModel
import com.study.app.cinemabooking.data.models.FavoriteMovie
import com.study.app.cinemabooking.databinding.FragmentHomeBinding
import com.study.app.cinemabooking.ui.activity.CinemaDetailActivity
import com.study.app.cinemabooking.ui.activity.TicketsActivity
import com.study.app.cinemabooking.utils.OnMovieItemClickListener
import com.study.app.cinemabooking.utils.RecyclerViewAdapter
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Locale


class HomeFragment : Fragment() {
    private lateinit var binding: FragmentHomeBinding
    private lateinit var itemClickListener: OnMovieItemClickListener

    private val allCinemas = mutableListOf<Cinema>()
    private val filteredCinemas = mutableListOf<Cinema>()
    private lateinit var adapter: RecyclerViewAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        itemClickListener = object : OnMovieItemClickListener {
            override fun onMovieItemClickListener(cinema: Cinema) {
                RetrofitInstance.retrofitClient.getCinemaInfo(cinema.id)
                    .enqueue(object : Callback<CinemaDetailModel> {
                        override fun onResponse(
                            call: Call<CinemaDetailModel>,
                            response: Response<CinemaDetailModel>
                        ) {
                            if (response.isSuccessful && response.body() != null) {
                                val detail = response.body()!!
                                val intent = Intent(requireContext(), CinemaDetailActivity::class.java)
                                intent.putExtra("CINEMA_DETAIL", detail)
                                startActivity(intent)
                            } else {
                                Log.e("ERROR", "Response is empty or not successful")
                            }
                        }

                        override fun onFailure(call: Call<CinemaDetailModel>, t: Throwable) {
                            Log.e("ERROR", "Network error: ${t.localizedMessage}")
                        }
                    })
            }

            override fun onFavoriteMovieItemClickListener(cinema: FavoriteMovie) {}
        }

        adapter = RecyclerViewAdapter(filteredCinemas, itemClickListener)
        binding.rv.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rv.adapter = adapter

        loadCinemaList()

        binding.searchBar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterCinemaList(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun loadCinemaList() {
        val totalPages = 5
        var completedRequests = 0

        for (i in 1..totalPages) {
            RetrofitInstance.retrofitClient.getCinemaList(i, "FILM").enqueue(object : Callback<CinemaModel> {
                override fun onResponse(call: Call<CinemaModel>, response: Response<CinemaModel>) {
                    if (response.isSuccessful && response.body() != null) {
                        val items = response.body()?.items ?: emptyList()
                        allCinemas.addAll(items)
                        completedRequests++
                        if (completedRequests == totalPages) {
                            filterCinemaList(binding.searchBar.text.toString())
                        }
                    } else {
                        Log.e("ERROR", "Response is empty or not successful")
                    }
                }

                override fun onFailure(call: Call<CinemaModel>, t: Throwable) {
                    Log.e("ERROR", "Failed to load data: ${t.message}")
                }
            })
        }
    }

    private fun filterCinemaList(query: String) {
        filteredCinemas.clear()
        if (query.isBlank()) {
            filteredCinemas.addAll(allCinemas)
        } else {
            val lowerQuery = query.lowercase(Locale.getDefault())
            filteredCinemas.addAll(allCinemas.filter {
                it.nameRu?.lowercase(Locale.getDefault())?.contains(lowerQuery) == true
            })
        }
        adapter.notifyDataSetChanged()
    }

    companion object {
        fun newInstance() = HomeFragment()
    }
}


