
package com.example.rajatrip;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import android.content.Intent;
public class Itinerary4D3NActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_itinerary_4d3n);
        setContentView(R.layout.activity_itinerary_4d3n);

        TextView tabFasilitas = findViewById(R.id.tabItinerary4D3NFasilitas);

        tabFasilitas.setOnClickListener(v -> {
            Intent intent = new Intent(
                Itinerary4D3NActivity.this,
                Fasilitas4D3NActivity.class
            );
            startActivity(intent);
        });

        TextView tabGaleri = findViewById(R.id.tabItinerary4D3NGaleri);

        tabGaleri.setOnClickListener(v -> {
            Intent intent = new Intent(
                Itinerary4D3NActivity.this,
                Galeri4D3NActivity.class
            );
            startActivity(intent);
        });

        TextView tabUlasan = findViewById(R.id.tabItinerary4D3NUlasan);

        tabUlasan.setOnClickListener(v -> {
            Intent intent = new Intent(
                Itinerary4D3NActivity.this,
                Ulasan4D3NActivity.class
            );

            startActivity(intent);
        });

        TextView tvHeader = findViewById(R.id.tvItinerary4D3NHeaderTitle);
        TextView btnKembali = findViewById(R.id.btnItinerary4D3NBack);

        String tripTitle = getIntent().getStringExtra("trip_title");

        if (tripTitle != null) {
            tvHeader.setText(tripTitle);
        }

        btnKembali.setOnClickListener(v -> finish());
    }
}
