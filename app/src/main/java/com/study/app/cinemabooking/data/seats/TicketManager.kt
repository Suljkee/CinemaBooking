package com.study.app.cinemabooking.data.seats

import android.content.Context
import android.util.Log
import android.widget.Toast
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.study.app.cinemabooking.data.models.Ticket
import java.text.FieldPosition
import java.text.SimpleDateFormat
import java.util.Date

object TicketManager {
    private val firebaseFirestore = Firebase.firestore

    fun newTicket(id : String, position: Int, movie : String, cost : String, context: Context){
        val seat = hashMapOf(
            "userId" to id,
            "seat" to position,
            "movie" to movie,
            "date" to getTodayDate(),
            "cost" to cost
        )

        firebaseFirestore.collection("movieTickets")
            .add(seat)
            .addOnSuccessListener { documentReference ->
                Log.e("TAG", "Успешно")
                Toast.makeText(context, "Билет забронирован", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener { e ->
                Log.e("Error", e.toString())
            }
    }

    fun getUserTickets(id: String, callback: (List<Ticket>) -> Unit){
        firebaseFirestore.collection("movieTickets")
            .whereEqualTo("userId", id)
            .get()
            .addOnSuccessListener { result ->
                val tickets = result.documents.map { doc ->
                    Ticket(
                        doc.getString("movie")?: "",
                        doc.getLong("seat")?.toInt() ?: 0,
                        doc.getString("date")?: "",
                        doc.getString("cost")?: ""
                    )
                }
                callback(tickets)
            }
    }

    fun getTodayDate(): String {
        val sdf = SimpleDateFormat("dd/MM/yyyy")
        return sdf.format(Date())
    }
}