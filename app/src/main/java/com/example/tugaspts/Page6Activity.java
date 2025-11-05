package com.example.tugaspts;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Page6Activity extends AppCompatActivity {
    public static final String EXTRA_KECEPATAN = "EXTRA_KECEPATAN";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_page6);


    }

    public void PilihSame(View view) {
        Intent intent = new Intent(this, Page7Activity.class);
        intent.putExtras(getIntent());
        intent.putExtra(EXTRA_KECEPATAN, "Sameday");
        startActivity(intent);
    }

    public void PilihNext(View view) {
        Intent intent = new Intent(this, Page7Activity.class);
        intent.putExtras(getIntent());
        intent.putExtra(EXTRA_KECEPATAN, "Nextday");
        startActivity(intent);

    }

    public void PilihRegular(View view) {
        Intent intent = new Intent(this, Page7Activity.class);
        intent.putExtras(getIntent());
        intent.putExtra(EXTRA_KECEPATAN, "Regular");
        startActivity(intent);
    }

    public void PilihEkonomi(View view) {
        Intent intent = new Intent(this, Page7Activity.class);
        intent.putExtras(getIntent());
        intent.putExtra(EXTRA_KECEPATAN, "Ekonomi");
        startActivity(intent);

    }
}
