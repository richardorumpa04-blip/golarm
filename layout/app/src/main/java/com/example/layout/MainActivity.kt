package com.example.layout

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// Pastikan class ini dieja dan diimpor dengan benar
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi komponen
        // Gunakan TextView dan Button (bukan View) untuk tipe yang lebih spesifik
        val tvMessage = findViewById<TextView>(R.id.tvMessage)
        val btnClick = findViewById<Button>(R.id.btnClick)

        // Menetapkan listener untuk tombol
        btnClick.setOnClickListener {
            tvMessage.text = "Tombol Sudah diKlik!"
        }
    }
}