package com.study.app.cinemabooking.ui.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.study.app.cinemabooking.R
import com.study.app.cinemabooking.databinding.ActivityCinemaListBinding
import com.study.app.cinemabooking.ui.fragments.FavoritesFragment
import com.study.app.cinemabooking.ui.fragments.HomeFragment
import com.study.app.cinemabooking.ui.fragments.ProfileFragment

class CinemaListActivity : AppCompatActivity() {
    private lateinit var binding : ActivityCinemaListBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCinemaListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadFragment(HomeFragment.newInstance())
        binding.bottomNavigationView.selectedItemId = R.id.nav_home

        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            val fragment: Fragment = when (item.itemId) {
                R.id.nav_home -> HomeFragment()
                R.id.nav_profile -> ProfileFragment()
                R.id.nav_like -> FavoritesFragment()
                else -> return@setOnItemSelectedListener false
            }
            loadFragment(fragment)
            true
        }
    }

    private fun loadFragment(fragment: Fragment){
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}