package com.example.project5xipplgareal;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {
    private TextView texttitle, texthitung, texthasil;
    String hitung;
    double hasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        texthitung = findViewById(R.id.texthitung);
        texthasil = findViewById(R.id.texthasil);

        Intent intent = getIntent();
        if(intent.hasExtra(MainActivity.EXTRA_HITUNG)) {
            hitung = intent.getStringExtra(MainActivity.EXTRA_HITUNG);
            texthitung.setText(hitung + "=");
        }
        if(intent.hasExtra(MainActivity.EXTRA_HASIL)){
            double hasil = intent.getDoubleExtra(MainActivity.EXTRA_HASIL,0);
            if(hitung.contains("/")){
                texthasil.setText(hasil+"");

        } else {
            texthasil.setText(hasil+"");
        }
    }
}}