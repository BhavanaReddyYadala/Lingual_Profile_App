package com.example.myapplication2

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import android.content.Intent
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var textToAnimate: String
    private var index = 0
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        tvWelcome = findViewById(R.id.tvWelcome)

        // Get language from ProfileActivity
        val language = intent.getStringExtra("LANGUAGE") ?: "English"

        textToAnimate = when (language) {
            "हिन्दी" -> "स्वागत है"
            "తెలుగు" -> "స్వాగతం"
            "தமிழ்" -> "வரவேற்கிறோம்"
            else -> "Welcome"
        }

        startTypeWriter()

    }

    val gender = intent.getStringExtra("GENDER") ?: ""

    // TYPEWRITER ANIMATION
    private fun startTypeWriter() {
        tvWelcome.text = ""
        index = 0

        handler.postDelayed(object : Runnable {
            override fun run() {
                if (index < textToAnimate.length) {
                    tvWelcome.append(textToAnimate[index].toString())
                    index++
                    handler.postDelayed(this, 120)
                }
            }
        }, 300)
    }

    // MENU
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_home, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.menu_dashboard) {
            val intent = Intent(this@HomeActivity, LanguageActivity::class.java)
            startActivity(intent)
            return true
        }
        return super.onOptionsItemSelected(item)
    }



}
