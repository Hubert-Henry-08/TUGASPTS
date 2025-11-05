package com.example.tugaspts;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Page4Activity extends AppCompatActivity {
    public static final String EXTRA_NAMA = "EXTRA_NAMA";
    public static final String EXTRA_ALAMAT = "EXTRA_ALAMAT";
    public static final String EXTRA_TELEPON = "EXTRA_TELEPON";

    EditText etNama, etAlamat, etNo;
    RadioButton rbIna, rbBrun, rbMalay;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_page4);
        etNama = findViewById(R.id.etNama);
        etAlamat = findViewById(R.id.etAlamat);
        etNo = findViewById(R.id.etNo);
        rbIna = findViewById(R.id.rbIna);
        rbBrun = findViewById(R.id.rbBrun);
        rbMalay = findViewById(R.id.rbMalay);

        Button btnLogin = findViewById(R.id.btnLogin);
        btnLogin.setOnClickListener(v -> {
            String nama = etNama.getText().toString();
            String alamat = etAlamat.getText().toString();
            String no = etNo.getText().toString();

            String negara = "";
            if (rbIna.isChecked()) {
                negara = "+62";
            } else if (rbBrun.isChecked()) {
                negara = "+673";
            } else if (rbMalay.isChecked()) {
                negara = "+60";
            }

            String telepon = negara + " " + no;

            Intent intent = new Intent(this, Page5Activity.class);
            intent.putExtra(EXTRA_NAMA, nama);
            intent.putExtra(EXTRA_ALAMAT, alamat);
            intent.putExtra(EXTRA_TELEPON, telepon);
            startActivity(intent);
        });

        }
}