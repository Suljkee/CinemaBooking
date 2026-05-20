package com.study.app.cinemabooking.utils

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.recyclerview.widget.RecyclerView
import com.study.app.cinemabooking.R

class SeatAdapter(
    private val seats: List<Boolean>,
    private val onClick: (Int) -> Unit
) : RecyclerView.Adapter<SeatAdapter.SeatViewHolder>() {

    private var selectedPosition: Int? = null

    inner class SeatViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val seatBtn: View = view.findViewById(R.id.seat_btn)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SeatViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_seat, parent, false)
        return SeatViewHolder(view)
    }

    override fun onBindViewHolder(holder: SeatViewHolder, position: Int) {
        val isReserved = seats[position]

        if (isReserved) {
            holder.seatBtn.isSelected = true
        } else {
            holder.seatBtn.isSelected = position == selectedPosition
        }

        holder.seatBtn.setOnClickListener {
            if (!isReserved) {
                val previousSelected = selectedPosition
                selectedPosition = position

                notifyItemChanged(previousSelected ?: RecyclerView.NO_POSITION)
                notifyItemChanged(position)

                onClick(position)
            }
        }
    }

    override fun getItemCount(): Int = seats.size
}
