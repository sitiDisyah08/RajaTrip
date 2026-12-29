package com.example.rajatrip;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

public class Itinerary5D4NActivity extends Activity {

    private boolean isFavorite = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_itinerary_5d4n);

        // Tombol kembali
        TextView btnBack = findViewById(R.id.btnItinerary5D4NBack);
        btnBack.setOnClickListener(v -> finish());

        // Tombol favorit
        TextView btnFavorite =
            findViewById(R.id.btnItinerary5D4NFavorite);

        btnFavorite.setOnClickListener(v -> {
            isFavorite = !isFavorite;

            if (isFavorite) {
                btnFavorite.setText("♥");
            } else {
                btnFavorite.setText("♡");
            }
        });

        // Tombol share
        TextView btnShare =
            findViewById(R.id.btnItinerary5D4NShare);

        btnShare.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");

            shareIntent.putExtra(
                Intent.EXTRA_TEXT,
                "Itinerary Open Trip Raja Ampat 5D4N"
            );

            startActivity(
                Intent.createChooser(
                    shareIntent,
                    "Bagikan itinerary"
                )
            );
        });

        // Tab Fasilitas 5D4N
        TextView tabFasilitas =
            findViewById(R.id.tabItinerary5D4NFasilitas);

        tabFasilitas.setOnClickListener(v -> {
            Intent intent = new Intent(
                Itinerary5D4NActivity.this,
                Fasilitas5D4NActivity.class
            );

            startActivity(intent);
        });

        // Tab Galeri 5D4N
        TextView tabGaleri =
            findViewById(R.id.tabItinerary5D4NGaleri);

        tabGaleri.setOnClickListener(v -> {
            Intent intent = new Intent(
                Itinerary5D4NActivity.this,
                Galeri5D4NActivity.class
            );

            startActivity(intent);
        });

        // TAB ULASAN 5D4N
        TextView tabUlasan = findViewById(R.id.tabItinerary5D4NUlasan);

        tabUlasan.setOnClickListener(v -> {
            Intent intent = new Intent(
                Itinerary5D4NActivity.this,
                Ulasan5D4NActivity.class
            );
            startActivity(intent);
        });
    }
}
