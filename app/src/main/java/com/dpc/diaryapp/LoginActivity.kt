package com.dpc.diaryapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class LoginActivity : AppCompatActivity() {
    private lateinit var etPin: EditText
    private lateinit var btnLogin: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etPin = findViewById(R.id.etPin)
        btnLogin = findViewById(R.id.btnLogin)

        val sharedPref = getSharedPreferences("DiaryPrefs", MODE_PRIVATE)
        val savedPin = sharedPref.getString("pin", null)

        btnLogin.setOnClickListener {
            val enteredPin = etPin.text.toString()
            if (savedPin == null) {
                // First time setup
                sharedPref.edit().putString("pin", enteredPin).apply()
                goToMain()
            } else if (enteredPin == savedPin) {
                goToMain()
            } else {
                Toast.makeText(this, "Incorrect PIN", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun goToMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
