package com.example.tugaspts;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Page8Activity extends AppCompatActivity {

    String nama, alamat, telepon, layanan, kecepatan, bayar;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_page8);

        TextView txtRingkasan = findViewById(R.id.txtRingkasan);

        Intent intent = getIntent();
        nama = intent.getStringExtra(Page4Activity.EXTRA_NAMA);
        alamat = intent.getStringExtra(Page4Activity.EXTRA_ALAMAT);
        telepon = intent.getStringExtra(Page4Activity.EXTRA_TELEPON);
        layanan = intent.getStringExtra(Page5Activity.EXTRA_LAYANAN);
        kecepatan = intent.getStringExtra(Page6Activity.EXTRA_KECEPATAN);
        bayar = intent.getStringExtra(Page7Activity.EXTRA_PEMBAYARAN);

        txtRingkasan.setText(
                "Nama: " + nama + "\n" +
                        "Alamat: " + alamat + "\n" +
                        "Telepon: " + telepon + "\n" +
                        "Layanan: " + layanan + "\n" +
                        "Kecepatan: " + kecepatan + "\n" +
                        "Pembayaran: " + bayar
        );
    }

    public void kePage9(View view) {
        Intent intent = new Intent(Page8Activity.this, Page9Activity.class);
        intent.putExtra(Page4Activity.EXTRA_NAMA, nama);
        intent.putExtra(Page4Activity.EXTRA_ALAMAT, alamat);
        intent.putExtra(Page4Activity.EXTRA_TELEPON, telepon);
        intent.putExtra(Page5Activity.EXTRA_LAYANAN, layanan);
        intent.putExtra(Page6Activity.EXTRA_KECEPATAN, kecepatan);
        intent.putExtra(Page7Activity.EXTRA_PEMBAYARAN, bayar);
        startActivity(intent);
    }
}
