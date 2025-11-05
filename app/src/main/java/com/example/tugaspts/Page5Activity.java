package com.example.tugaspts;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Page5Activity extends AppCompatActivity {
    public static final String EXTRA_LAYANAN = "EXTRA_LAYANAN";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_page5);

    }

    public void PilihKargo(View view) {
        Intent intent = new Intent(this, Page6Activity.class);
        intent.putExtras(getIntent());
        intent.putExtra(EXTRA_LAYANAN, "Kargo");
        startActivity(intent);


    }

    public void PilihPickup(View view) {
        Intent intent = new Intent(this, Page6Activity.class);
        intent.putExtras(getIntent());
        intent.putExtra(EXTRA_LAYANAN, "Pickup");
        startActivity(intent);

    }

    public void pilihTemperatue(View view) {
        Intent intent = new Intent(this, Page6Activity.class);
        intent.putExtras(getIntent());
        intent.putExtra(EXTRA_LAYANAN, "Temperature");
        startActivity(intent);

    }

    public void PilihAsuransi(View view) {
        Intent intent = new Intent(this, Page6Activity.class);
        intent.putExtras(getIntent());
        intent.putExtra(EXTRA_LAYANAN, "Asuransi");
        startActivity(intent);

    }
}