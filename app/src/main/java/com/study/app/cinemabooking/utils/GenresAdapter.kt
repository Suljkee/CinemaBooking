package com.study.app.cinemabooking.utils

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.study.app.cinemabooking.R
import com.study.app.cinemabooking.data.models.GenresModel

class GenresAdapter(private val genresList: List<GenresModel>) :
    RecyclerView.Adapter<GenresAdapter.GenresViewHolder>() {

    class GenresViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val text: TextView = itemView.findViewById(R.id.textAsd)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GenresViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.country_genres_item, parent, false)
        return GenresViewHolder(view)
    }

    override fun onBindViewHolder(holder: GenresViewHolder, position: Int) {
        holder.text.text = genresList[position].genre
    }

    override fun getItemCount(): Int = genresList.size
}
