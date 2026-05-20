package com.study.app.cinemabooking.data.auth

import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import com.study.app.cinemabooking.data.models.User

object UserPreference {

    private const val PREF_NAME = "app_prefs"
    private lateinit var preferences: SharedPreferences

    fun init(context: Context) {
        preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    fun saveUser(user : User){
        preferences.edit()
            .putString("id", user.id)
            .putString("name", user.fullName)
            .putString("email", user.email)
            .putString("password", user.password)
            .apply()

        Log.e("Log", user.toString())
    }

    fun getUser() : User {
        val id = preferences.getString("id", "").toString()
        val fullName = preferences.getString("name", "").toString()
        val email = preferences.getString("email", "").toString()
        val password = preferences.getString("password", "").toString()

        return User(id, fullName, email, password)
    }

    fun getIsLoginValue() : Boolean = preferences.getBoolean("isLogin", false)
    fun logInUser() = preferences.edit().putBoolean("isLogin", true).apply()
    fun logOutUser() = preferences.edit().clear().apply()
}