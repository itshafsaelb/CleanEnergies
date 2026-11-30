package com.hafsa.cleanenergies

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlinx.coroutines.Dispatchers.Main

class CleanLanding : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_clean_landing)


    }
    fun openLogin(v: View?) {
        val intent = Intent(this@CleanLanding, CleanLogin::class.java)
        startActivity(intent)
    }

    // Method for Signup button
    fun openMain(v: View?) {
        val intent = Intent(this@CleanLanding, Main::class.java)
        startActivity(intent)
    }
}