package com.example.tienda

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.tienda.databinding.ActivityMainBinding
import com.example.tienda.ui.fragments.*
import com.example.tienda.utils.SessionManager

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val role = SessionManager.getUserRole(this)


        if (role != "admin") {
            binding.bottomNavigation.menu.findItem(R.id.nav_admin).isVisible = false
        }


        replaceFragment(ShopFragment())


        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_shop -> replaceFragment(ShopFragment())
                R.id.nav_history -> replaceFragment(HistoryFragment())
                R.id.nav_profile -> replaceFragment(ProfileFragment())
                R.id.nav_admin -> replaceFragment(AdminFragment()) // Solo visible si es admin
            }
            true
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.mainFragmentContainer, fragment)
            .commit()
    }
}

