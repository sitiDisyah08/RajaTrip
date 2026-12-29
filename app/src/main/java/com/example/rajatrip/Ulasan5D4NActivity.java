package com.example.rajatrip;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageView;

public class Ulasan5D4NActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ulasan_5d4n);

        ImageView btnKembali =
            findViewById(R.id.btnUlasan5D4NBack);

        btnKembali.setOnClickListener(v -> {
            finish();
        });
    }
}
