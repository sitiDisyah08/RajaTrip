package com.example.rajatrip;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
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

        // Header judul paket
        tvDetailHeaderTitle = findViewById(R.id.tvDetailHeaderTitle);

        // Tombol header
        View btnDetailBack = findViewById(R.id.btnDetailBack);
        btnDetailFavorite = findViewById(R.id.btnDetailFavorite);
        View btnDetailShare = findViewById(R.id.btnDetailShare);

        // Tab navigasi
        tabTentang = findViewById(R.id.tabTentang);
        tabItinerary = findViewById(R.id.tabItinerary);
        tabFasilitas = findViewById(R.id.tabFasilitas);
        tabGaleri = findViewById(R.id.tabGaleri);
        tabUlasan = findViewById(R.id.tabUlasan);

        // Ambil data paket dari halaman sebelumnya
        Intent receivedIntent = getIntent();

        tripTitle = receivedIntent.getStringExtra("trip_title");
        tripPrice = receivedIntent.getStringExtra("trip_price");
        tripRating = receivedIntent.getStringExtra("trip_rating");
        tripLocation = receivedIntent.getStringExtra("trip_location");

        // Tampilkan judul paket
        if (tvDetailHeaderTitle != null
                && tripTitle != null
                && !tripTitle.trim().isEmpty()) {
            tvDetailHeaderTitle.setText(tripTitle);
        }

        // Tombol kembali
        if (btnDetailBack != null) {
            btnDetailBack.setOnClickListener(v -> finish());
        }

        // Tombol favorit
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

        // Tombol bagikan
        if (btnDetailShare != null) {
            btnDetailShare.setOnClickListener(v -> shareTrip());
        }

        // Halaman awal: Tentang Paket
        updateActiveTab(R.id.tabTentang);

        // Tab Tentang
        if (tabTentang != null) {
            tabTentang.setOnClickListener(v -> {
                updateActiveTab(R.id.tabTentang);
                scrollToSection(R.id.sectionTentang);
            });
        }

        // Tab Itinerary: buka halaman itinerary
        if (tabItinerary != null) {
            tabItinerary.setOnClickListener(v -> {
                updateActiveTab(R.id.tabItinerary);

                Intent intent = new Intent(
                        DetailTripActivity.this,
                        ItineraryActivity.class
                );

                intent.putExtra("trip_title", tripTitle);
                intent.putExtra("trip_price", tripPrice);
                intent.putExtra("trip_rating", tripRating);
                intent.putExtra("trip_location", tripLocation);

                startActivity(intent);
            });
        }

        // Tab Fasilitas
        if (tabFasilitas != null) {
            tabFasilitas.setOnClickListener(v -> {
                updateActiveTab(R.id.tabFasilitas);
                scrollToSection(R.id.sectionFasilitas);
            });
        }

        // Tab Galeri
        if (tabGaleri != null) {
            tabGaleri.setOnClickListener(v -> {
                updateActiveTab(R.id.tabGaleri);
                scrollToSection(R.id.sectionGaleri);
            });
        }

        // Tab Ulasan
        if (tabUlasan != null) {
            tabUlasan.setOnClickListener(v -> {
                updateActiveTab(R.id.tabUlasan);
                scrollToSection(R.id.sectionUlasan);
            });
        }
    }

    // Bagikan informasi paket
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

    // Gulir ke bagian tertentu
    private void scrollToSection(int sectionId) {
        View section = findViewById(sectionId);
        ScrollView scrollView = findViewById(R.id.detailContentScroll);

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

            scrollView.smoothScrollTo(0, Math.max(0, targetY));
        });
    }

    // Atur warna dan ketebalan tab aktif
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
