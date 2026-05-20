package com.study.app.cinemabooking.ui.fragments

import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
import com.study.app.cinemabooking.R
import com.study.app.cinemabooking.data.auth.AuthorizationUser
import com.study.app.cinemabooking.data.auth.UserPreference
import com.study.app.cinemabooking.data.models.User
import com.study.app.cinemabooking.data.seats.TicketManager
import com.study.app.cinemabooking.databinding.FragmentProfileBinding
import com.study.app.cinemabooking.utils.TicketAdapter
import kotlinx.coroutines.launch


class ProfileFragment : Fragment() {
    private lateinit var binding: FragmentProfileBinding
    private lateinit var authorizationUser: AuthorizationUser
    private val firebaseFirestore = Firebase.firestore
    private val auth = FirebaseAuth.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        authorizationUser = AuthorizationUser(requireContext())
        val user = UserPreference.getUser()

        binding.name.setText(user.fullName)
        binding.email.setText(user.email)
        binding.password.setText(user.password)

        TicketManager.getUserTickets(user.id) { tickets ->
            val adapter = TicketAdapter(tickets)
            binding.rv.layoutManager = LinearLayoutManager(requireContext())
            binding.rv.adapter = adapter
        }

        binding.outBtn.setOnClickListener {
            showLogoutDialog()
        }

        setupChangeListener(binding.name, binding.nameChange, "fullName", user)
        setupChangeListener(binding.email, binding.emailChange, "email", user)
        setupChangeListener(binding.password, binding.passwordChange, "password", user)
    }

    private fun showLogoutDialog() {
        val dialog = AlertDialog.Builder(requireContext())
            .setTitle("Выход из аккаунта")
            .setMessage("Вы уверены, что хотите выйти из аккаунта?")
            .setPositiveButton("Да") { dialog, _ ->
                lifecycleScope.launch {
                    authorizationUser.logOutUser()
                }
                dialog.dismiss()
            }
            .setNegativeButton("Нет", null)
            .create()

        dialog.window?.attributes?.windowAnimations = R.style.DialogAnimation
        dialog.show()

        dialog.getButton(AlertDialog.BUTTON_NEGATIVE)?.setTextColor(ContextCompat.getColor(requireContext(), R.color.blue))
        dialog.getButton(AlertDialog.BUTTON_POSITIVE)?.setTextColor(ContextCompat.getColor(requireContext(), R.color.blue))
    }



    private fun setupChangeListener(editText: EditText, textView: TextView, field: String, user: User) {
        textView.setOnClickListener {
            if (editText.isEnabled) {
                val newValue = editText.text.toString()
                if (field == "fullName") {
                    firebaseFirestore.collection("users")
                        .document(user.id)
                        .update(field, newValue)
                        .addOnSuccessListener {
                            Toast.makeText(context, "Имя сохранено", Toast.LENGTH_SHORT).show()
                            val updatedUser = user.copy(fullName = newValue)
                            UserPreference.saveUser(updatedUser)
                        }
                } else {
                    updateFirebaseAuth(field, newValue, user)
                }

                editText.isEnabled = false
                textView.text = "Изменить"
            } else {
                editText.isEnabled = true
                editText.requestFocus()
                textView.text = "Сохранить"
            }
        }
    }

    private fun updateFirebaseAuth(field: String, newValue: String, user: User) {
        val currentUser = auth.currentUser
        if (currentUser != null) {
            val task = when (field) {
                "email" -> currentUser.updateEmail(newValue)
                "password" -> currentUser.updatePassword(newValue)
                else -> null
            }

            task?.addOnSuccessListener {
                Toast.makeText(context, "$field сохранён", Toast.LENGTH_SHORT).show()
                val updatedUser = when (field) {
                    "email" -> user.copy(email = newValue)
                    "password" -> user.copy(password = newValue)
                    else -> user
                }
                UserPreference.saveUser(updatedUser)
            }?.addOnFailureListener {
                Toast.makeText(context, "Ошибка при обновлении $field", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
