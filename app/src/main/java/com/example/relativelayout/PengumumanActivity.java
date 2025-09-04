package com.example.relativelayout;


import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PengumumanActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pengumuman);

        TextView txtPengumuman = findViewById(R.id.txt_pengumuman);

        String nama = getIntent().getStringExtra("nama");

        String pengumuman = "Halo " + nama + ",\n\n"
                + "📢 Pengumuman terbaru:\n"
                + "- Tanggal 5 September 2025 Kuliah Libur\n"
                + "- Batas pengumpulan tugas Mobile: 4 September 2025\n"
                + "- Ujian Tengah Semester dimulai pada 10 Oktober 2025";

        txtPengumuman.setText(pengumuman);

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



