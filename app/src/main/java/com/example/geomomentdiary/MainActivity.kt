package com.example.geomomentdiary

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val user = etUsername.text.toString()
            val pass = etPassword.text.toString()

            if (user.isNotEmpty() && pass.isNotEmpty()) {
                // Pindah ke halaman kedua
                val intent = Intent(this, DiaryActivity::class.java)
                startActivity(intent)
                finish() // Menutup halaman login biar gak bisa back lagi
            } else {
                Toast.makeText(this, "Isi dulu username & password-nya!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}