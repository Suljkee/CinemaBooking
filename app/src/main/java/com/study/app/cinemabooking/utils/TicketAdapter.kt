package com.study.app.cinemabooking.utils

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.study.app.cinemabooking.data.models.Ticket
import com.study.app.cinemabooking.databinding.TicketsItemBinding

class TicketAdapter(private val tickets: List<Ticket>) : RecyclerView.Adapter<TicketAdapter.TicketViewHolder>() {

    inner class TicketViewHolder(val binding: TicketsItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(ticket: Ticket) {
            binding.moveName.text = "Фильм :${ticket.movie}"
            binding.seat.text = "Место: ${ticket.seat}"
            binding.date.text = "Дата: ${ticket.date}"
            binding.cost.text = "Цена: ${ticket.cost}"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TicketViewHolder {
        val binding = TicketsItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TicketViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TicketViewHolder, position: Int) {
        holder.bind(tickets[position])
    }

    override fun getItemCount(): Int = tickets.size
}
