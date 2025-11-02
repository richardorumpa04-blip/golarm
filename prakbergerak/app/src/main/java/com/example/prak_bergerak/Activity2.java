package com.example.prak_bergerak;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Activity2 extends AppCompatActivity {

    private Button btnKembali;
    private TextView tvDataDiterima;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Pastikan R.layout.activity_2 sesuai dengan nama file XML Anda
        setContentView(R.layout.activity_2);

        // 1. INISIALISASI KOMPONEN UI
        btnKembali = findViewById(R.id.btnKembali); // ID dari activity_2.xml
        tvDataDiterima = findViewById(R.id.tvDataDiterima); // ID dari activity_2.xml

        // 2. LOGIKA TOMBOL KEMBALI (Intent Eksplisit ke MainActivity)
        btnKembali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Membuat Intent Eksplisit untuk kembali ke Activity1 (MainActivity)
                Intent intentKembali = new Intent(Activity2.this, MainActivity.class);

                // Menjalankan Intent
                startActivity(intentKembali);

                // Menutup Activity2 (opsional, tapi disarankan)
                finish();
            }
        });

        // 3. LOGIKA PENERIMAAN DATA (Tugas 2)
        menerimaData();
    }

    /**
     * Method untuk menerima data yang dikirim dari Activity1
     */
    private void menerimaData() {
        Intent intent = getIntent();

        // Periksa apakah intent membawa data (Extras)
        if (intent != null && intent.getExtras() != null) {
            // Ambil data menggunakan kunci "KEY_DATA" (harus sama persis dengan yang dikirim)
            String dataDiterima = intent.getStringExtra("KEY_DATA");

            if (dataDiterima != null) {
                // Tampilkan di Logcat
                Log.d("Activity2_Data", "Data Diterima: " + dataDiterima);

                // TAMPILKAN di TextView
                tvDataDiterima.setText("Pesan Diterima:\n" + dataDiterima);

                // Beri notifikasi ke pengguna
                Toast.makeText(this, "Data sukses diterima!", Toast.LENGTH_SHORT).show();
            } else {
                tvDataDiterima.setText("Activity 1 tidak mengirim data.");
            }
        }
    }
}