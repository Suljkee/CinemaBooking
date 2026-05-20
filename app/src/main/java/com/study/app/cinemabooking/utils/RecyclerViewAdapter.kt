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
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import com.study.app.cinemabooking.R
import com.study.app.cinemabooking.data.models.Cinema

class RecyclerViewAdapter(
    private val cinemas: List<Cinema>,
    private val itemClickListener: OnMovieItemClickListener
) : RecyclerView.Adapter<RecyclerViewAdapter.ViewHolder>() {

    class ViewHolder(item: View) : RecyclerView.ViewHolder(item) {
        val poster: ImageView = item.findViewById(R.id.imageViewPoster)
        val title: TextView = item.findViewById(R.id.name)
        val year: TextView = item.findViewById(R.id.year)
        val rating: TextView = item.findViewById(R.id.rating)
        val like: ImageView = item.findViewById(R.id.like)
    }

    private val userId = FirebaseAuth.getInstance().currentUser?.uid
    private val firestore = FirebaseFirestore.getInstance()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.cinema_item, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = cinemas.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val cinema = cinemas[position]

        Glide.with(holder.itemView.context)
            .load(cinema.posterUrlPreview)
            .into(holder.poster)

        holder.title.text = cinema.nameRu
        holder.year.text = cinema.year.toString()
        holder.rating.text = cinema.ratingKinopoisk.toString()

        if (cinema.ratingKinopoisk != null && cinema.ratingKinopoisk > 3.0) {
            holder.rating.setTextColor(Color.GREEN)
        } else {
            holder.rating.setTextColor(Color.RED)
        }

        holder.itemView.setOnClickListener {
            itemClickListener.onMovieItemClickListener(cinema)
        }

        if (userId != null) {
            val favDocRef = firestore
                .collection("users")
                .document(userId)
                .collection("favorites")
                .document(cinema.id.toString())

            favDocRef.get().addOnSuccessListener { document ->
                if (document.exists()) {
                    holder.like.setImageResource(R.drawable.red_heart)
                } else {
                    holder.like.setImageResource(R.drawable.black_heart)
                }
            }.addOnFailureListener {
                Log.e("FIRESTORE", "Ошибка при получении избранного: ${it.message}")
            }

            holder.like.setOnClickListener {
                favDocRef.get().addOnSuccessListener { document ->
                    if (document.exists()) {
                        favDocRef.delete()
                            .addOnSuccessListener {
                                holder.like.setImageResource(R.drawable.black_heart)
                            }
                            .addOnFailureListener {
                                Log.e("FIRESTORE", "Ошибка удаления из избранного: ${it.message}")
                            }
                    } else {
                        val favData = hashMapOf(
                            "id" to (cinema.id),
                            "name" to (cinema.nameRu ?: ""),
                            "year" to (cinema.year ?: 0),
                            "rating" to (cinema.ratingKinopoisk ?: 0.0),
                            "posterUrl" to (cinema.posterUrlPreview ?: "")
                        )

                        favDocRef.set(favData)
                            .addOnSuccessListener {
                                holder.like.setImageResource(R.drawable.red_heart)
                            }
                            .addOnFailureListener {
                                Log.e("FIRESTORE", "Ошибка добавления в избранное: ${it.message}")
                            }
                    }
                }
            }

        }
    }
}
