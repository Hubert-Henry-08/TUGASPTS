package com.example.tugaspts;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Page7Activity extends AppCompatActivity {
    public static final String EXTRA_PEMBAYARAN = "EXTRA_PEMBAYARAN";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_page7);

    }

    public void pilihCOD(View view) {
        Intent intent = new Intent(this, Page8Activity.class);
        intent.putExtras(getIntent());
        intent.putExtra(EXTRA_PEMBAYARAN, "COD");
        startActivity(intent);


    }

    public void pilihEwallet(View view) {
        Intent intent = new Intent(this, Page8Activity.class);
        intent.putExtras(getIntent());
        intent.putExtra(EXTRA_PEMBAYARAN, "E-Wallet");
        startActivity(intent);

    }
}