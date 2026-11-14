package com.example.rajatrip;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

public class ItineraryActivity extends Activity {

    private boolean isFavorite = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_itinerary);

        TextView tvHeaderTitle = findViewById(R.id.tvItineraryHeaderTitle);
        TextView btnFavorite = findViewById(R.id.btnItineraryFavorite);
        View btnBack = findViewById(R.id.btnItineraryBack);
        View btnShare = findViewById(R.id.btnItineraryShare);

        // Ambil judul paket dari halaman Tentang
        String tripTitle = getIntent().getStringExtra("trip_title");

        if (tripTitle != null && !tripTitle.trim().isEmpty()) {
            tvHeaderTitle.setText(tripTitle);
        }

        // Tombol kembali ke halaman Tentang
        btnBack.setOnClickListener(v -> finish());

        // Tombol favorit
        btnFavorite.setOnClickListener(v -> {
            isFavorite = !isFavorite;
            btnFavorite.setText(isFavorite ? "♥" : "♡");
            btnFavorite.setTextColor(
                    isFavorite ? 0xFFFF6B6B : 0xFFFFFFFF
            );

            Toast.makeText(
                    this,
                    isFavorite ? "Ditambahkan ke favorit"
                            : "Dihapus dari favorit",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // Tombol bagikan
        btnShare.setOnClickListener(v -> {
            String title = tvHeaderTitle.getText().toString();

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    title + "\nItinerary perjalanan Raja Ampat."
            );

            startActivity(Intent.createChooser(
                    shareIntent,
                    "Bagikan itinerary"
            ));
        });

        // Tab Tentang kembali ke halaman detail paket
        findViewById(R.id.tabItineraryTentang).setOnClickListener(v ->
                finish()
        );

        // Tab Itinerary adalah halaman yang sedang aktif
        findViewById(R.id.tabItineraryActive).setOnClickListener(v -> {
            Toast.makeText(
                    this,
                    "Kamu sedang melihat Itinerary",
                    Toast.LENGTH_SHORT
            ).show();
        });

        findViewById(R.id.tabItineraryFasilitas).setOnClickListener(v -> {
            Intent intent = new Intent(
                ItineraryActivity.this,
                FasilitasActivity.class
            );
            intent.putExtra("trip_title", tripTitle);
            startActivity(intent);
        });

        findViewById(R.id.tabItineraryGaleri).setOnClickListener(v -> {
            Intent intent = new Intent(
                ItineraryActivity.this,
                GaleriActivity.class
            );
            intent.putExtra("trip_title", tripTitle);
            startActivity(intent);
        });

        findViewById(R.id.tabItineraryUlasan).setOnClickListener(v -> {
            Intent intent = new Intent(
                ItineraryActivity.this,
                UlasanActivity.class
            );

            intent.putExtra("trip_title", tripTitle);
            startActivity(intent);
        });
    }
}
