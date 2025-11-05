package com.example.tugaspts;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Page3Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_page3);

    }

    public void PilihBack2(View view) {
        Intent intent = new Intent(this,Page2Activity.class);
        startActivity(intent);
    }

    public void PilihNext4(View view) {
        Intent intent = new Intent(this,Page4Activity.class);
        startActivity(intent);
    }
}