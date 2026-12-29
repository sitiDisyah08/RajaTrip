package com.example.rajatrip;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

public class DetailTrip5D4NActivity extends Activity {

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
        setContentView(R.layout.activity_detail_trip_5d4n);

        // Menghubungkan komponen XML
        tvDetailTripTitle = findViewById(R.id.tvDetailTripTitle5D4N);
        tvDetailPrice = findViewById(R.id.tvDetailPrice5D4N);
        tvDetailRating = findViewById(R.id.tvDetailRating5D4N);
        tvDetailLocation = findViewById(R.id.tvDetailLocation5D4N);

        // Mengambil data dari OpenTripActivity
        Intent intent = getIntent();

        tripTitle = intent.getStringExtra("trip_title");
        tripPrice = intent.getStringExtra("trip_price");
        tripRating = intent.getStringExtra("trip_rating");
        tripLocation = intent.getStringExtra("trip_location");
        tripDuration = intent.getStringExtra("trip_duration");

        // Data default
        if (tripTitle == null || tripTitle.isEmpty()) {
            tripTitle = "Open Trip Misool 5D4N";
        }

        if (tripPrice == null || tripPrice.isEmpty()) {
            tripPrice = "Rp 6.500.000";
        }

        if (tripRating == null || tripRating.isEmpty()) {
            tripRating = "4.7 (642 ulasan)";
        }

        if (tripLocation == null || tripLocation.isEmpty()) {
            tripLocation = "Raja Ampat, Papua Barat";
        }

        if (tripDuration == null || tripDuration.isEmpty()) {
            tripDuration = "5 Hari 4 Malam";
        }

        // Menampilkan data trip
        tvDetailTripTitle.setText(tripTitle);
        tvDetailPrice.setText(tripPrice + " / orang");
        tvDetailRating.setText("⭐ " + tripRating);
        tvDetailLocation.setText("📍 " + tripLocation);

        // Tombol kembali
        View btnBackDetail = findViewById(R.id.btnBackDetail5D4N);

        if (btnBackDetail != null) {
            btnBackDetail.setOnClickListener(v -> finish());
        }

        // Tombol favorit
        btnFavoriteDetail = findViewById(R.id.btnFavoriteDetail5D4N);

        if (btnFavoriteDetail != null) {
            btnFavoriteDetail.setOnClickListener(v -> {
                isFavorite = !isFavorite;

                if (isFavorite) {
                    btnFavoriteDetail.setText("♥");

                    Toast.makeText(
                        DetailTrip5D4NActivity.this,
                        "Ditambahkan ke favorit",
                        Toast.LENGTH_SHORT
                    ).show();

                } else {
                    btnFavoriteDetail.setText("♡");

                    Toast.makeText(
                        DetailTrip5D4NActivity.this,
                        "Dihapus dari favorit",
                        Toast.LENGTH_SHORT
                    ).show();
                }
            });
        }

        // Tombol share
        View btnShareDetail = findViewById(R.id.btnShareDetail5D4N);

        if (btnShareDetail != null) {
            btnShareDetail.setOnClickListener(v -> {

                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");

                shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    tripTitle
                        + "\nLokasi: " + tripLocation
                        + "\nHarga: " + tripPrice
                        + "\nDurasi: " + tripDuration
                );

                startActivity(Intent.createChooser(
                    shareIntent,
                    "Bagikan paket trip"
                ));
            });
        }

        // Tombol itinerary
        View tabItinerary = findViewById(R.id.tabItinerary5D4N);

        if (tabItinerary != null) {
            tabItinerary.setOnClickListener(v -> {

                Intent itineraryIntent = new Intent(
                    DetailTrip5D4NActivity.this,
                    Itinerary5D4NActivity.class
                );

                kirimDataTrip(itineraryIntent);

                startActivity(itineraryIntent);
            });
        }

        // Tombol fasilitas
        View tabFasilitas = findViewById(R.id.tabFasilitas5D4N);

        if (tabFasilitas != null) {
            tabFasilitas.setOnClickListener(v -> {

                Intent fasilitasIntent = new Intent(
                    DetailTrip5D4NActivity.this,
                    Fasilitas5D4NActivity.class
                );

                fasilitasIntent.putExtra("trip_title", tripTitle);

                startActivity(fasilitasIntent);
            });
        }

        // Tombol galeri
        View tabGaleri = findViewById(R.id.tabGaleri5D4N);

        if (tabGaleri != null) {
            tabGaleri.setOnClickListener(v -> {

                Intent galeriIntent = new Intent(
                    DetailTrip5D4NActivity.this,
                    Galeri5D4NActivity.class
                );

                galeriIntent.putExtra("trip_title", tripTitle);

                startActivity(galeriIntent);
            });
        }

        // Tombol ulasan
        View tabUlasan = findViewById(R.id.tabUlasan5D4N);

        if (tabUlasan != null) {
            tabUlasan.setOnClickListener(v -> {

                Intent ulasanIntent = new Intent(
                    DetailTrip5D4NActivity.this,
                    Ulasan5D4NActivity.class
                );

                ulasanIntent.putExtra("trip_title", tripTitle);

                startActivity(ulasanIntent);
            });
        }

        // Tombol pesan sekarang
        View btnPesanSekarang = findViewById(R.id.btnPesanSekarang5D4N);

        if (btnPesanSekarang != null) {
            btnPesanSekarang.setOnClickListener(v -> {

                Intent pesanIntent = new Intent(
                    DetailTrip5D4NActivity.this,
                    PesanPaketActivity.class
                );

                kirimDataTrip(pesanIntent);

                startActivity(pesanIntent);
            });
        }
    }

    // Method untuk mengirim data trip
    private void kirimDataTrip(Intent intent) {
        intent.putExtra("trip_title", tripTitle);
        intent.putExtra("trip_price", tripPrice);
        intent.putExtra("trip_rating", tripRating);
        intent.putExtra("trip_location", tripLocation);
        intent.putExtra("trip_duration", tripDuration);
    }
}
