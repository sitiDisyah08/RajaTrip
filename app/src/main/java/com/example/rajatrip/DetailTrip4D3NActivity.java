
package com.example.rajatrip;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

public class DetailTrip4D3NActivity extends Activity {

    private boolean isFavorite = false;

    private TextView tvDetailTripTitle;
    private TextView tvDetailPrice;
    private TextView tvDetailRating;
    private TextView tvDetailLocation;
    private TextView btnFavoriteDetail;

    private String tripTitle = "";
    private String tripPrice = "";
    private String tripRating = "";
    private String tripLocation = "";
    private String tripDuration = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_trip_4d3n);

        // Menghubungkan komponen XML
        tvDetailTripTitle = findViewById(R.id.tvDetailTripTitle4D3N);
        tvDetailPrice = findViewById(R.id.tvDetailPrice4D3N);
        tvDetailRating = findViewById(R.id.tvDetailRating4D3N);
        tvDetailLocation = findViewById(R.id.tvDetailLocation4D3N);

        // Mengambil data dari OpenTripActivity
        Intent intent = getIntent();

        tripTitle = intent.getStringExtra("trip_title");
        tripPrice = intent.getStringExtra("trip_price");
        tripRating = intent.getStringExtra("trip_rating");
        tripLocation = intent.getStringExtra("trip_location");
        tripDuration = intent.getStringExtra("trip_duration");

        // Data default
        if (tripTitle == null || tripTitle.isEmpty()) {
            tripTitle = "Open Trip Raja Ampat 4D3N";
        }

        if (tripPrice == null || tripPrice.isEmpty()) {
            tripPrice = "Rp5.500.000";
        }

        if (tripRating == null || tripRating.isEmpty()) {
            tripRating = "4.9 (1.2k ulasan)";
        }

        if (tripLocation == null || tripLocation.isEmpty()) {
            tripLocation = "Raja Ampat, Papua Barat";
        }

        if (tripDuration == null || tripDuration.isEmpty()) {
            tripDuration = "4 Hari 3 Malam";
        }

        // Menampilkan data trip
        tvDetailTripTitle.setText(tripTitle);
        tvDetailPrice.setText(tripPrice + " / orang");
        tvDetailRating.setText("⭐ " + tripRating);
        tvDetailLocation.setText("📍 " + tripLocation);

        // Tombol kembali
        View btnBackDetail = findViewById(R.id.btnBackDetail4D3N);

        if (btnBackDetail != null) {
            btnBackDetail.setOnClickListener(v -> finish());
        }

        // Tombol favorit
        btnFavoriteDetail = findViewById(R.id.btnFavoriteDetail4D3N);

        if (btnFavoriteDetail != null) {
            btnFavoriteDetail.setOnClickListener(v -> {
                isFavorite = !isFavorite;

                if (isFavorite) {
                    btnFavoriteDetail.setText("♥");
                    Toast.makeText(
                        DetailTrip4D3NActivity.this,
                        "Ditambahkan ke favorit",
                        Toast.LENGTH_SHORT
                    ).show();
                } else {
                    btnFavoriteDetail.setText("♡");
                    Toast.makeText(
                        DetailTrip4D3NActivity.this,
                        "Dihapus dari favorit",
                        Toast.LENGTH_SHORT
                    ).show();
                }
            });
        }

        // Tombol share
        View btnShareDetail = findViewById(R.id.btnShareDetail4D3N);

        if (btnShareDetail != null) {
            btnShareDetail.setOnClickListener(v -> {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");

                shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    tripTitle + "\nHarga: " + tripPrice
                        + "\nDurasi: " + tripDuration
                );

                startActivity(Intent.createChooser(
                    shareIntent,
                    "Bagikan paket trip"
                ));
            });
        }

        // Tombol itinerary
        View tabItinerary = findViewById(R.id.tabItinerary4D3N);

        if (tabItinerary != null) {
            tabItinerary.setOnClickListener(v -> {
                Intent itineraryIntent = new Intent(
                    DetailTrip4D3NActivity.this,
                    Itinerary4D3NActivity.class
                );

                itineraryIntent.putExtra("trip_title", tripTitle);
                itineraryIntent.putExtra("trip_price", tripPrice);
                itineraryIntent.putExtra("trip_rating", tripRating);
                itineraryIntent.putExtra("trip_location", tripLocation);
                itineraryIntent.putExtra("trip_duration", tripDuration);

                startActivity(itineraryIntent);
            });
        }

        // Tombol fasilitas
        View tabFasilitas = findViewById(R.id.tabFasilitas4D3N);

        if (tabFasilitas != null) {
            tabFasilitas.setOnClickListener(v -> {
                Intent fasilitasIntent = new Intent(
                    DetailTrip4D3NActivity.this,
                    Fasilitas4D3NActivity.class
                );

                fasilitasIntent.putExtra("trip_title", tripTitle);

                startActivity(fasilitasIntent);
            });
        }

        // Tombol galeri
        View tabGaleri = findViewById(R.id.tabGaleri4D3N);

        if (tabGaleri != null) {
            tabGaleri.setOnClickListener(v -> {
                Intent galeriIntent = new Intent(
                    DetailTrip4D3NActivity.this,
                    Galeri4D3NActivity.class
                );

                galeriIntent.putExtra("trip_title", tripTitle);

                startActivity(galeriIntent);
            });
        }

        // Tombol ulasan
        View tabUlasan = findViewById(R.id.tabUlasan4D3N);

        if (tabUlasan != null) {
            tabUlasan.setOnClickListener(v -> {
                Intent ulasanIntent = new Intent(
                    DetailTrip4D3NActivity.this,
                    UlasanActivity.class
                );

                ulasanIntent.putExtra("trip_title", tripTitle);

                startActivity(ulasanIntent);
            });
        }

        // Tombol pesan sekarang
        View btnPesanSekarang = findViewById(R.id.btnPesanSekarang4D3N);

        if (btnPesanSekarang != null) {
            btnPesanSekarang.setOnClickListener(v -> {
                Intent pesanIntent = new Intent(
                    DetailTrip4D3NActivity.this,
                    PesanPaketActivity.class
                );

                pesanIntent.putExtra("trip_title", tripTitle);
                pesanIntent.putExtra("trip_price", tripPrice);
                pesanIntent.putExtra("trip_duration", tripDuration);
                pesanIntent.putExtra("trip_rating", tripRating);
                pesanIntent.putExtra("trip_location", tripLocation);

                startActivity(pesanIntent);
            });
        }
    }
}
