package com.example.rajatrip;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class DetailTripActivity extends Activity {

    private boolean isFavorite = false;

    private TextView tvDetailHeaderTitle;
    private TextView btnDetailFavorite;

    private TextView tabTentang;
    private TextView tabItinerary;
    private TextView tabFasilitas;
    private TextView tabGaleri;
    private TextView tabUlasan;

    private String tripTitle;
    private String tripPrice;
    private String tripRating;
    private String tripLocation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_trip);

        // HEADER JUDUL PAKET
        tvDetailHeaderTitle = findViewById(R.id.tvDetailHeaderTitle);

        // TOMBOL HEADER
        View btnDetailBack = findViewById(R.id.btnDetailBack);
        btnDetailFavorite = findViewById(R.id.btnDetailFavorite);
        View btnDetailShare = findViewById(R.id.btnDetailShare);

        // TOMBOL PESAN SEKARANG
        View btnPesanSekarang = findViewById(R.id.btnPesanSekarang);

        // TAB NAVIGASI
        tabTentang = findViewById(R.id.tabTentang);
        tabItinerary = findViewById(R.id.tabItinerary);
        tabFasilitas = findViewById(R.id.tabFasilitas);
        tabGaleri = findViewById(R.id.tabGaleri);
        tabUlasan = findViewById(R.id.tabUlasan);

        // AMBIL DATA PAKET DARI HALAMAN SEBELUMNYA
        Intent receivedIntent = getIntent();

        tripTitle = receivedIntent.getStringExtra("trip_title");
        tripPrice = receivedIntent.getStringExtra("trip_price");
        tripRating = receivedIntent.getStringExtra("trip_rating");
        tripLocation = receivedIntent.getStringExtra("trip_location");

        // TAMPILKAN JUDUL PAKET
        if (tvDetailHeaderTitle != null
                && tripTitle != null
                && !tripTitle.trim().isEmpty()) {

            tvDetailHeaderTitle.setText(tripTitle);
        }

        // TOMBOL KEMBALI
        if (btnDetailBack != null) {
            btnDetailBack.setOnClickListener(v -> finish());
        }

        // TOMBOL FAVORIT
        if (btnDetailFavorite != null) {
            btnDetailFavorite.setOnClickListener(v -> {

                isFavorite = !isFavorite;

                btnDetailFavorite.setText(isFavorite ? "♥" : "♡");

                btnDetailFavorite.setTextColor(
                        isFavorite ? 0xFFFF6B6B : 0xFFFFFFFF
                );

                Toast.makeText(
                        DetailTripActivity.this,
                        isFavorite
                                ? "Ditambahkan ke favorit"
                                : "Dihapus dari favorit",
                        Toast.LENGTH_SHORT
                ).show();
            });
        }

        // TOMBOL BAGIKAN
        if (btnDetailShare != null) {
            btnDetailShare.setOnClickListener(v -> shareTrip());
        }

        // TOMBOL PESAN SEKARANG
        if (btnPesanSekarang != null) {
            btnPesanSekarang.setOnClickListener(v -> {

                Intent intent = new Intent(
                        DetailTripActivity.this,
                        PesanPaketActivity.class
                );

                // KIRIM INFORMASI PAKET
                intent.putExtra("trip_title", tripTitle);
                intent.putExtra("trip_price", tripPrice);
                intent.putExtra("trip_rating", tripRating);
                intent.putExtra("trip_location", tripLocation);

                startActivity(intent);
            });
        }

        // HALAMAN AWAL: TENTANG PAKET
        updateActiveTab(R.id.tabTentang);

        // TAB TENTANG
        if (tabTentang != null) {
            tabTentang.setOnClickListener(v -> {
                updateActiveTab(R.id.tabTentang);
                scrollToSection(R.id.sectionTentang);
            });
        }


// TAB ITINERARY
        if (tabItinerary != null) {
            tabItinerary.setOnClickListener(v -> {

                updateActiveTab(R.id.tabItinerary);

                Intent intent;

                // Jika paket 4D3N, buka halaman itinerary baru
                if (tripTitle != null &&
                    tripTitle.toUpperCase().contains("4D3N")) {

                    intent = new Intent(
                        DetailTripActivity.this,
                        Itinerary4D3NActivity.class
                    );

                } else {

                    // Paket 3D2N tetap menggunakan halaman lama
                    intent = new Intent(
                        DetailTripActivity.this,
                        ItineraryActivity.class
                    );
                }

                intent.putExtra("trip_title", tripTitle);
                intent.putExtra("trip_price", tripPrice);
                intent.putExtra("trip_rating", tripRating);
                intent.putExtra("trip_location", tripLocation);

                startActivity(intent);
            });
        }

        // TAB FASILITAS
        if (tabFasilitas != null) {
            tabFasilitas.setOnClickListener(v -> {
                updateActiveTab(R.id.tabFasilitas);
                scrollToSection(R.id.sectionFasilitas);
            });
        }

        // TAB GALERI
        if (tabGaleri != null) {
            tabGaleri.setOnClickListener(v -> {
                updateActiveTab(R.id.tabGaleri);
                scrollToSection(R.id.sectionGaleri);
            });
        }

        // TAB ULASAN
        if (tabUlasan != null) {
            tabUlasan.setOnClickListener(v -> {
                updateActiveTab(R.id.tabUlasan);
                scrollToSection(R.id.sectionUlasan);
            });
        }
    }

    // BAGIKAN INFORMASI PAKET
    private void shareTrip() {

        String title = tripTitle != null && !tripTitle.isEmpty()
                ? tripTitle
                : "Open Trip Raja Ampat";

        String location = tripLocation != null
                ? tripLocation
                : "Raja Ampat, Papua Barat";

        String price = tripPrice != null
                ? tripPrice
                : "Hubungi penyedia paket";

        String rating = tripRating != null
                ? tripRating
                : "Belum tersedia";

        String message = title
                + "\nLokasi: " + location
                + "\nHarga: " + price
                + "\nRating: " + rating;

        Intent shareIntent = new Intent(Intent.ACTION_SEND);

        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, message);

        startActivity(Intent.createChooser(
                shareIntent,
                "Bagikan paket Open Trip"
        ));
    }

    // GULIR KE BAGIAN TERTENTU
    private void scrollToSection(int sectionId) {

        View section = findViewById(sectionId);

        ScrollView scrollView =
                findViewById(R.id.detailContentScroll);

        if (section == null || scrollView == null) {
            return;
        }

        scrollView.post(() -> {

            int[] scrollPosition = new int[2];
            int[] sectionPosition = new int[2];

            scrollView.getLocationOnScreen(scrollPosition);
            section.getLocationOnScreen(sectionPosition);

            int targetY = scrollView.getScrollY()
                    + sectionPosition[1]
                    - scrollPosition[1];

            scrollView.smoothScrollTo(
                    0,
                    Math.max(0, targetY)
            );
        });
    }

    // ATUR WARNA DAN KETEBALAN TAB AKTIF
    private void updateActiveTab(int selectedTabId) {

        TextView[] tabs = {
                tabTentang,
                tabItinerary,
                tabFasilitas,
                tabGaleri,
                tabUlasan
        };

        for (TextView tab : tabs) {

            if (tab == null) {
                continue;
            }

            boolean selected = tab.getId() == selectedTabId;

            tab.setTextColor(
                    selected ? 0xFF005B63 : 0xFF64748B
            );

            tab.setTypeface(
                    null,
                    selected ? Typeface.BOLD : Typeface.NORMAL
            );
        }
    }
}
