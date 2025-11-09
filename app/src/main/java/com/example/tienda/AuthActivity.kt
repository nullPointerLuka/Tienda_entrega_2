package com.example.tienda

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.tienda.ui.fragments.WelcomeFragment
import com.example.tienda.utils.SessionManager

class AuthActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val userEmail = SessionManager.getUserEmail(this)

        if (!userEmail.isNullOrEmpty()) {

            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }


        setContentView(R.layout.activity_auth)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.authFragmentContainer, WelcomeFragment())
                .commit()
        }
    }
}
