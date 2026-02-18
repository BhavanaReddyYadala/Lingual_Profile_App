package com.example.myapplication2

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Menu
import android.view.MenuItem
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LanguageActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_language)

        val container = findViewById<LinearLayout>(R.id.languageContainer)
        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val tvSubtitle = findViewById<TextView>(R.id.tvSubtitle)

        // Get Data from ProfileActivity
        val name = intent.getStringExtra("NAME") ?: ""
        val language = intent.getStringExtra("LANGUAGE") ?: "English"

        // Welcome text based on language
        val welcomeText = when (language) {

            "తెలుగు" -> "స్వాగతం $name"                // Telugu
            "हिन्दी" -> "स्वागत है $name"              // Hindi
            "தமிழ்" -> "வரவேற்கிறோம் $name"            // Tamil
            "ಕನ್ನಡ" -> "ಸ್ವಾಗತ $name"                  // Kannada
            "മലയാളം" -> "സ്വാഗതം $name"              // Malayalam
            "मराठी" -> "स्वागत आहे $name"              // Marathi
            "বাংলা" -> "স্বাগতম $name"                 // Bengali
            "ગુજરાતી" -> "સ્વાગત છે $name"             // Gujarati
            "ਪੰਜਾਬੀ" -> "ਸਵਾਗਤ ਹੈ $name"              // Punjabi
            "اردو" -> "خوش آمدید $name"               // Urdu

            "English" -> "Welcome $name"
            "Français" -> "Bienvenue $name"            // French
            "Español" -> "Bienvenido $name"            // Spanish
            "Deutsch" -> "Willkommen $name"            // German
            "Português" -> "Bem-vindo $name"           // Portuguese
            "العربية" -> "مرحبًا $name"                // Arabic
            "日本語" -> "ようこそ $name"                 // Japanese
            "한국어" -> "환영합니다 $name"               // Korean
            "中文" -> "欢迎 $name"                      // Chinese
            "Italiano" -> "Benvenuto $name"            // Italian

            else -> "Hello! $name Forgot selecting language?"
        }


        // Typewriter Animation
        typeWriterEffect(tvWelcome, welcomeText)

        // Subtitle Fade Animation
        tvSubtitle.alpha = 0f
        tvSubtitle.animate()
            .alpha(1f)
            .setDuration(1500)
            .setStartDelay(1200)
            .start()
    }

    // Typewriter Effect
    private fun typeWriterEffect(textView: TextView, text: String) {
        textView.text = ""
        val handler = Handler(Looper.getMainLooper())

        for (i in text.indices) {
            handler.postDelayed({
                textView.text = text.substring(0, i + 1)
            }, (i * 70).toLong())
        }
    }

    // 3 Dots Menu
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_language, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {

            R.id.menu_dashboard -> {
                startActivity(Intent(this, MainActivity::class.java))
                true
            }

            R.id.menu_profile -> {
                startActivity(Intent(this, ProfileActivity::class.java))
                true
            }

            R.id.menu_settings -> {
                startActivity(Intent(this, SettingsActivity::class.java))
                return true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}

