package com.example.relativelayout;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class JadwalKuliahActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jadwal_kuliah);

        TextView jadwalTitle = findViewById(R.id.jadwal_title);
        TextView listJadwal = findViewById(R.id.list_jadwal);

        // Ambil data otomatis dari MainActivity
        String nama = getIntent().getStringExtra("nama");
        String nim = getIntent().getStringExtra("nim");
        String jurusan = getIntent().getStringExtra("jurusan");

        // Tampilkan identitas mahasiswa
        jadwalTitle.setText("Jadwal Kuliah\n" + nama + " (" + nim + " - " + jurusan + ")");

        // Jadwal otomatis (contoh tetap)
        String jadwal = "Senin : Algoritma - 08:00\n"
                + "Selasa : Basis Data - 10:00\n"
                + "Rabu : Jaringan Komputer - 13:00\n"
                + "Kamis : Mobile Programming - 08:00\n"
                + "Jumat : Pancasila - 09:00";

        listJadwal.setText(jadwal);
    }
}




