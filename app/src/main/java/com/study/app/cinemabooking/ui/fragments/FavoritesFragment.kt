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
import androidx.recyclerview.widget.GridLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
import com.study.app.cinemabooking.R
import com.study.app.cinemabooking.data.cinemaSearch.RetrofitInstance
import com.study.app.cinemabooking.data.models.Cinema
import com.study.app.cinemabooking.data.models.CinemaDetailModel
import com.study.app.cinemabooking.data.models.FavoriteMovie
import com.study.app.cinemabooking.databinding.FragmentFavoritesBinding
import com.study.app.cinemabooking.ui.activity.CinemaDetailActivity
import com.study.app.cinemabooking.utils.FavoritesAdapter
import com.study.app.cinemabooking.utils.OnMovieItemClickListener
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Locale


class FavoritesFragment : Fragment(), OnMovieItemClickListener {
    private lateinit var binding: FragmentFavoritesBinding
    private val favoriteList = mutableListOf<FavoriteMovie>()
    private val filteredList = mutableListOf<FavoriteMovie>()
    private lateinit var adapter: FavoritesAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = FavoritesAdapter(filteredList, this)
        binding.rv.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rv.adapter = adapter

        loadFavorites()

        // Отслеживаем изменения в EditText
        binding.searchBar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterFavorites(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun loadFavorites() {
        val userId = FirebaseAuth.getInstance().currentUser?.uid ?: return
        val db = Firebase.firestore

        db.collection("users")
            .document(userId)
            .collection("favorites")
            .get()
            .addOnSuccessListener { result ->
                favoriteList.clear()
                for (doc in result) {
                    val movie = doc.toObject(FavoriteMovie::class.java)
                    favoriteList.add(movie)
                }
                filterFavorites(binding.searchBar.text.toString())
            }
            .addOnFailureListener {
                Log.e("FAVORITES", "Error loading favorites: ${it.message}")
            }
    }

    private fun filterFavorites(query: String) {
        filteredList.clear()
        if (query.isBlank()) {
            filteredList.addAll(favoriteList)
        } else {
            val lowerQuery = query.lowercase(Locale.getDefault())
            filteredList.addAll(favoriteList.filter {
                it.name.lowercase(Locale.getDefault()).contains(lowerQuery)
            })
        }
        adapter.notifyDataSetChanged()
    }

    override fun onMovieItemClickListener(cinema: Cinema) {}

    override fun onFavoriteMovieItemClickListener(cinema: FavoriteMovie) {
        RetrofitInstance.retrofitClient.getCinemaInfo(cinema.id.toInt())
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
                        Log.e("ERROR", "Code: ${response.code()}, Message: ${response.message()}")
                    }
                }

                override fun onFailure(call: Call<CinemaDetailModel>, t: Throwable) {
                    Log.e("ERROR", "Network error: ${t.localizedMessage}")
                }
            })
    }
}

