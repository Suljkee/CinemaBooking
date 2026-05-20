package com.study.app.cinemabooking.ui.activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.study.app.cinemabooking.R
import com.study.app.cinemabooking.data.auth.AuthorizationUser
import com.study.app.cinemabooking.databinding.ActivityAuthBinding
import kotlinx.coroutines.launch

class AuthActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAuthBinding
    private lateinit var authorizationUser: AuthorizationUser

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAuthBinding.inflate(layoutInflater)
        setContentView(binding.root)
        authorizationUser = AuthorizationUser(this)
        updateUI()

        binding.signInBtn.setOnClickListener {
            val email = binding.emailInputIn.text.toString()
            val password = binding.passwordInputIn.text.toString()

            if (email.isBlank() || password.isBlank()){
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                val result = authorizationUser.signInUser(email, password)

                if (result.isSuccess){
                    Toast.makeText(this@AuthActivity, "Вход выполнен успешно", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this@AuthActivity, CinemaListActivity::class.java))
                    finish()
                }else{
                    Toast.makeText(this@AuthActivity, "Ошибка: ${result.exceptionOrNull()?.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }

        binding.signUpBtn.setOnClickListener {
            val fullName = binding.fullNameInputUp.text.toString()
            val email = binding.emailInputUp.text.toString()
            val password = binding.passwordInputUp.text.toString()

            if (fullName.isBlank() || email.isBlank() || password.isBlank()){
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                Log.d("AuthDebug", "Начинаем регистрацию: $email")

                val result = authorizationUser.signUpUser(email, password, fullName)

                Log.d("AuthDebug", "Результат регистрации: ${result.isSuccess}, ошибка: ${result.exceptionOrNull()?.message}")

                if (result.isSuccess){
                    Toast.makeText(this@AuthActivity, "Вход выполнен успешно", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this@AuthActivity, CinemaListActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this@AuthActivity, "Ошибка: ${result.exceptionOrNull()?.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }

    }

    private fun updateUI() {
        binding.signInUI.setOnClickListener {
            binding.signIn.visibility = View.VISIBLE
            binding.signUp.visibility = View.GONE
            binding.signInUI.setBackgroundResource(R.drawable.blue_drawble)
            binding.signInUI.setTextColor(ContextCompat.getColor(this, R.color.white))
            binding.signUpUI.setBackgroundResource(R.drawable.gray_drawble)
            binding.signUpUI.setTextColor(ContextCompat.getColor(this, R.color.dark_gray))
        }

        binding.signUpUI.setOnClickListener {
            binding.signUp.visibility = View.VISIBLE
            binding.signIn.visibility = View.GONE
            binding.signInUI.setBackgroundResource(R.drawable.gray_drawble)
            binding.signInUI.setTextColor(ContextCompat.getColor(this, R.color.dark_gray))
            binding.signUpUI.setBackgroundResource(R.drawable.blue_drawble)
            binding.signUpUI.setTextColor(ContextCompat.getColor(this, R.color.white))
        }
    }
}