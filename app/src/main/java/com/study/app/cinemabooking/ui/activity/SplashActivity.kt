package com.study.app.cinemabooking.ui.activity

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.study.app.cinemabooking.R
import com.study.app.cinemabooking.data.auth.UserPreference

@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.splash_activity)
        UserPreference.init(this)
        val handler = Handler(Looper.getMainLooper())
        handler.postDelayed({
            if (UserPreference.getIsLoginValue()){
                startActivity(Intent(this, CinemaListActivity::class.java))
            }else{
                startActivity(Intent(this, AuthActivity::class.java))
            }
        }, 2000)
    }
}