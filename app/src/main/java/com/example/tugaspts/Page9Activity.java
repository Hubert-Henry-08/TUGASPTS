package com.example.tugaspts;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Page9Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_page9);

        Toast.makeText(this, "barang anda akan segera dikirim", Toast.LENGTH_SHORT).show();
    }

    public void Selesai(View view) {
        Intent intent = new Intent(this,MainActivity.class);
        startActivity(intent);
    }
}