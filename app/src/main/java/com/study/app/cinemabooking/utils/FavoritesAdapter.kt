package com.study.app.cinemabooking.utils

import android.graphics.Color
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
import com.study.app.cinemabooking.R
import com.study.app.cinemabooking.data.models.FavoriteMovie

class FavoritesAdapter(
    private val favorites: MutableList<FavoriteMovie>,
    private val onMovieItemClickListener: OnMovieItemClickListener
) : RecyclerView.Adapter<FavoritesAdapter.FavoriteViewHolder>() {

    private val userId = FirebaseAuth.getInstance().currentUser?.uid ?: ""
    private val db = Firebase.firestore

    class FavoriteViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val poster: ImageView = view.findViewById(R.id.imageViewPoster)
        val title: TextView = view.findViewById(R.id.name)
        val year: TextView = view.findViewById(R.id.year)
        val rating: TextView = view.findViewById(R.id.rating)
        val like: ImageView = view.findViewById(R.id.like) // иконка сердца
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavoriteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.cinema_item, parent, false)
        return FavoriteViewHolder(view)
    }

    override fun onBindViewHolder(holder: FavoriteViewHolder, position: Int) {
        val movie = favorites[position]

        holder.title.text = movie.name
        holder.year.text = movie.year.toString()
        holder.rating.text = movie.rating.toString()
        holder.rating.setTextColor(
            if (movie.rating > 3.0) Color.GREEN else Color.RED
        )

        Glide.with(holder.itemView.context)
            .load(movie.posterUrl)
            .into(holder.poster)

        holder.like.setImageResource(R.drawable.red_heart)

        holder.itemView.setOnClickListener {
            onMovieItemClickListener.onFavoriteMovieItemClickListener(movie)
        }

        holder.like.setOnClickListener {
            db.collection("users")
                .document(userId)
                .collection("favorites")
                .document(movie.id.toString())
                .delete()
                .addOnSuccessListener {
                    favorites.removeAt(position)
                    notifyItemRemoved(position)
                    notifyItemRangeChanged(position, favorites.size)
                }
                .addOnFailureListener { e ->
                    Log.e("FavoritesAdapter", "Failed to remove favorite", e)
                }
        }
    }

    override fun getItemCount(): Int = favorites.size
}

