package com.example.rajatrip;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageView;

public class Ulasan4D3NActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ulasan_4d3n);

        ImageView btnKembali = findViewById(R.id.btnUlasan4D3NBack);

        btnKembali.setOnClickListener(v -> {
            finish();
        });
    }
}
