package com.example.myapplication2

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val etName = findViewById<EditText>(R.id.etName)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val radioMale = findViewById<RadioButton>(R.id.radioMale)
        val radioFemale = findViewById<RadioButton>(R.id.radioFemale)
        val spinner = findViewById<Spinner>(R.id.spLanguage)
        val btnContinue = findViewById<Button>(R.id.btnContinue)

        // Language options
        val languages = arrayOf(
            "తెలుగు",        // Telugu 
            "हिन्दी",        // Hindi
            "தமிழ்",         // Tamil
            "ಕನ್ನಡ",         // Kannada
            "മലയാളം",        // Malayalam
            "मराठी",         // Marathi
            "বাংলা",         // Bengali
            "ગુજરાતી",       // Gujarati
            "ਪੰਜਾਬੀ",        // Punjabi
            "اردو",          // Urdu
            "English",       // English
            "Français",      // French
            "Español",       // Spanish
            "Deutsch",       // German
            "Português",     // Portuguese
            "العربية",       // Arabic
            "日本語",        // Japanese
            "한국어",        // Korean
            "中文",           // Chinese
            "Italiano"       // Italian
        )


        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            languages
        )

        spinner.adapter = adapter


        btnContinue.setOnClickListener {

            val name = etName.text.toString().trim()
            val phone = etPhone.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val selectedLanguage = spinner.selectedItem?.toString() ?: ""

            //Name Validation
            if (name.isEmpty()) {
                etName.error = "Name is required"
                etName.requestFocus()
                return@setOnClickListener
            }

            if (!name.matches(Regex("^[a-zA-Z ]+$"))) {
                etName.error = "Enter proper name (letters only)"
                etName.requestFocus()
                return@setOnClickListener
            }

            //Phone Validation
            if (phone.isEmpty()) {
                etPhone.error = "Phone number is required"
                etPhone.requestFocus()
                return@setOnClickListener
            }

            if (phone.length != 10 || !phone.all { it.isDigit() }) {
                etPhone.error = "Enter valid 10-digit number"
                etPhone.requestFocus()
                return@setOnClickListener
            }

            //Email Validation
            if (email.isEmpty()) {
                etEmail.error = "Email is required"
                etEmail.requestFocus()
                return@setOnClickListener
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.error = "Enter valid email address"
                etEmail.requestFocus()
                return@setOnClickListener
            }

            //Gender Validation
            if (!radioMale.isChecked && !radioFemale.isChecked) {
                Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            //Language Validation
            if (selectedLanguage.isEmpty()) {
                Toast.makeText(this, "Please select language", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            //If everything is valid
            Toast.makeText(this, "Profile Created Successfully", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, LanguageActivity::class.java)
            intent.putExtra("NAME", name)
            intent.putExtra("LANGUAGE", selectedLanguage)
            startActivity(intent)
        }

    }
}

