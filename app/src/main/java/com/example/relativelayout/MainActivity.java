package com.example.relativelayout;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnJadwal, btnPengumuman;

    // Data mahasiswa otomatis
    String nama = "Yohanes Fabian Suryolaksono";
    String nim = "E41241221";
    String jurusan = "Teknik Informatika - Teknologi Informasi";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnJadwal = findViewById(R.id.btn_jadwal);
        btnPengumuman = findViewById(R.id.btn_Pengumuman);

        // ke Jadwal Kuliah
        btnJadwal.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, JadwalKuliahActivity.class);
            intent.putExtra("nama", nama);
            intent.putExtra("nim", nim);
            intent.putExtra("jurusan", jurusan);
            startActivity(intent);
        });

        // ke Pengumuman
        btnPengumuman.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PengumumanActivity.class);
            intent.putExtra("nama", nama);
            startActivity(intent);
        });

        showToast("onCreate dipanggil");
    }

    @Override
    protected void onStart() {
        super.onStart();
        showToast("onStart dipanggil");
    }

    @Override
    protected void onResume() {
        super.onResume();
        showToast("onResume dipanggil");
    }

    @Override
    protected void onPause() {
        super.onPause();
        showToast("onPause dipanggil");
    }

    @Override
    protected void onStop() {
        super.onStop();
        showToast("onStop dipanggil");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        showToast("onRestart dipanggil");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        showToast("onDestroy (OnDelete) dipanggil");
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}




