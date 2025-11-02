package com.example.prak_bergerak;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnToActivity2;
    private Button btnOpenBrowser;
    private Button btnOpenCamera;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Memuat layout activity_main.xml
        setContentView(R.layout.activity_main);

        // 1. Inisialisasi Komponen UI berdasarkan ID dari activity_main.xml
        btnToActivity2 = findViewById(R.id.btnToActivity2);
        btnOpenBrowser = findViewById(R.id.btnOpenBrowser);
        btnOpenCamera = findViewById(R.id.btnOpenCamera);

        // ---------------------------------------------------------------------
        // --- LOGIKA TOMBOL 1: Pindah ke Activity2 & Kirim Data (Tugas 2) ---
        // ---------------------------------------------------------------------
        btnToActivity2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Membuat Intent Eksplisit
                Intent intent = new Intent(MainActivity.this, Activity2.class);

                // Menambahkan Data ke Intent (Mengirim data dari Activity1 ke Activity2)
                String dataDikirim = "Hello Activity2! Data ini dikirim dari MainActivity (Activity 1).";
                // Kunci harus "KEY_DATA" dan sama persis dengan yang diambil di Activity2.java
                intent.putExtra("KEY_DATA", dataDikirim);

                // Menjalankan Intent
                startActivity(intent);
            }
        });

        // ---------------------------------------------------------------------
        // --- LOGIKA TOMBOL 2: Buka Browser (Intent Implisit - Tugas 1) ---
        // ---------------------------------------------------------------------
        btnOpenBrowser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. Definisikan URL dan buat objek Uri
                String url = "https://www.google.com";
                Uri webpage = Uri.parse(url);

                // 2. Buat Intent Implisit dengan ACTION_VIEW
                Intent intent = new Intent(Intent.ACTION_VIEW, webpage);

                // 3. Pastikan ada aplikasi yang bisa menangani Intent ini
                if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent);
                } else {
                    Toast.makeText(MainActivity.this, "Tidak ada aplikasi browser yang ditemukan.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // ---------------------------------------------------------------------
        // --- LOGIKA TOMBOL 3: Buka Kamera (Intent Implisit - Tugas 3) ---
        // ---------------------------------------------------------------------
        btnOpenCamera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. Buat Intent Implisit dengan ACTION_IMAGE_CAPTURE
                Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);

                // 2. Pastikan ada aplikasi kamera yang terinstal
                if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
                    startActivity(takePictureIntent);
                } else {
                    Toast.makeText(MainActivity.this, "Tidak ada aplikasi kamera yang tersedia.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}