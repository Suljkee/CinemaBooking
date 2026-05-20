package com.study.app.cinemabooking.data.auth

import android.content.Context
import android.content.Intent
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
import com.study.app.cinemabooking.data.models.User
import com.study.app.cinemabooking.ui.activity.AuthActivity
import kotlinx.coroutines.tasks.await

class AuthorizationUser(private val context: Context) {
    private val firebaseFirestore = Firebase.firestore
    private val auth = FirebaseAuth.getInstance()

    suspend fun signUpUser(email: String, password: String, fullName : String) : Result<User>{
        return try {
            val result = auth.createUserWithEmailAndPassword(email , password).await()
            val userId = result.user?.uid?: return Result.failure(Exception("Ошибка регистрации"))
            val user = User(userId, fullName, email, password)
            firebaseFirestore.collection("users").document(userId).set(user).await()
            UserPreference.saveUser(user)
            UserPreference.logInUser()
            Result.success(user)
        }catch (e: Exception){
            Result.failure(e)
        }
    }
    
    suspend fun signInUser(email : String, password: String) : Result<User>{
        return try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            val userId = result.user?.uid?: return Result.failure(Exception("Ошибка входа"))

            val userDocs = firebaseFirestore.collection("users").document(userId).get().await()
            val fullName = userDocs.getString("fullName")?: "Анонимный пользователь"
            val user = User(userId, fullName, email, password)
            UserPreference.saveUser(user)
            UserPreference.logInUser()
            Result.success(user)
        }catch (e : Exception){
            Result.failure(e)
        }
    }

    suspend fun logOutUser(){
        auth.signOut()
        UserPreference.logOutUser()
        context.startActivity(Intent(context, AuthActivity::class.java))
    }


}