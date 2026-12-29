package com.example.rajatrip;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class DestinasiActivity extends Activity {

    private RecyclerView rvDestinasi;
    private EditText etSearchDestinasi;

    // HEADER
    private TextView tvHeaderDestinasi;
    private TextView tvSubHeaderDestinasi;
    private TextView tvJudulListDestinasi;

    // BUTTON KATEGORI
    private TextView btnKategoriSemua;
    private TextView btnKategoriPulau;
    private TextView btnKategoriSnorkeling;
    private TextView btnKategoriTrekking;
    private TextView btnKategoriSpotFoto;

    // LIST DESTINASI
    private ArrayList<Destinasi> listDestinasi;
    private ArrayList<Destinasi> listFilter;

    private DestinasiAdapter adapter;

    private String kategoriAktif = "Semua";
    private String keyword = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_destinasi);

        // =========================================
        // INISIALISASI VIEW
        // =========================================

        rvDestinasi = findViewById(R.id.rvDestinasi);
        etSearchDestinasi = findViewById(R.id.etSearchDestinasi);

        tvHeaderDestinasi = findViewById(R.id.tvHeaderDestinasi);
        tvSubHeaderDestinasi = findViewById(R.id.tvSubHeaderDestinasi);
        tvJudulListDestinasi = findViewById(R.id.tvJudulListDestinasi);

        btnKategoriSemua = findViewById(R.id.btnKategoriSemua);
        btnKategoriPulau = findViewById(R.id.btnKategoriPulau);
        btnKategoriSnorkeling = findViewById(R.id.btnKategoriSnorkeling);
        btnKategoriTrekking = findViewById(R.id.btnKategoriTrekking);
        btnKategoriSpotFoto = findViewById(R.id.btnKategoriSpotFoto);

        rvDestinasi.setLayoutManager(
            new GridLayoutManager(this, 2)
        );

        // =========================================
        // INISIALISASI ARRAYLIST
        // =========================================

        listDestinasi = new ArrayList<>();
        listFilter = new ArrayList<>();

        // =========================================
        // KATEGORI SNORKELING
        // =========================================

        listDestinasi.add(new Destinasi(
            "Spot Snorkeling Arborek",
            "Raja Ampat, Papua Barat",
            "4.9",
            "1.2k",
            R.drawable.snorkeling_arborek,
            "Snorkeling"
        ));

        listDestinasi.add(new Destinasi(
            "Spot Snorkeling Friwen",
            "Raja Ampat, Papua Barat",
            "4.9",
            "1.1k",
            R.drawable.snorkeling_friwen,
            "Snorkeling"
        ));

        listDestinasi.add(new Destinasi(
            "Spot Snorkeling Manta Sandy",
            "Raja Ampat, Papua Barat",
            "5.0",
            "1.5k",
            R.drawable.snorkeling_manta_sandy,
            "Snorkeling"
        ));

        listDestinasi.add(new Destinasi(
            "Spot Snorkeling Yenbuba",
            "Raja Ampat, Papua Barat",
            "4.8",
            "950",
            R.drawable.snorkeling_yenbuba,
            "Snorkeling"
        ));

        listDestinasi.add(new Destinasi(
            "Spot Snorkeling Misool",
            "Raja Ampat, Papua Barat",
            "4.9",
            "1.3k",
            R.drawable.snorkeling_misool,
            "Snorkeling"
        ));

        listDestinasi.add(new Destinasi(
            "Spot Snorkeling Piaynemo",
            "Raja Ampat, Papua Barat",
            "4.9",
            "1.2k",
            R.drawable.snorkeling_piaynemo,
            "Snorkeling"
        ));

        // =========================================
        // KATEGORI PULAU
        // =========================================

        listDestinasi.add(new Destinasi(
            "Pulau Piaynemo",
            "Raja Ampat, Papua Barat",
            "4.9",
            "1.2k",
            R.drawable.destinasi_piaynemo,
            "Pulau"
        ));

        listDestinasi.add(new Destinasi(
            "Pulau Wayag",
            "Raja Ampat, Papua Barat",
            "5.0",
            "1.5k",
            R.drawable.destinasi_wayag,
            "Pulau"
        ));

        listDestinasi.add(new Destinasi(
            "Pulau Mansuar",
            "Raja Ampat, Papua Barat",
            "4.8",
            "950",
            R.drawable.destinasi_mansuar,
            "Pulau"
        ));

        listDestinasi.add(new Destinasi(
            "Pulau Arborek",
            "Raja Ampat, Papua Barat",
            "4.8",
            "1.0k",
            R.drawable.destinasi_arborek,
            "Pulau"
        ));

        listDestinasi.add(new Destinasi(
            "Pasir Timbul",
            "Raja Ampat, Papua Barat",
            "4.9",
            "1.1k",
            R.drawable.destinasi_pasir_timbul,
            "Pulau"
        ));

        listDestinasi.add(new Destinasi(
            "Misool",
            "Raja Ampat, Papua Barat",
            "4.9",
            "1.2k",
            R.drawable.destinasi_misool,
            "Pulau"
        ));

        // =========================================
        // KATEGORI TREKKING
        // =========================================

        listDestinasi.add(new Destinasi(
            "Trekking Piaynemo",
            "Raja Ampat, Papua Barat",
            "4.9",
            "1.2k",
            R.drawable.trekking_piaynemo,
            "Trekking"
        ));

        listDestinasi.add(new Destinasi(
            "Trekking Wayag",
            "Raja Ampat, Papua Barat",
            "5.0",
            "1.5k",
            R.drawable.trekking_wayag,
            "Trekking"
        ));

        listDestinasi.add(new Destinasi(
            "Trekking Telaga Bintang",
            "Raja Ampat, Papua Barat",
            "4.9",
            "1.1k",
            R.drawable.trekking_telaga_bintang,
            "Trekking"
        ));

        listDestinasi.add(new Destinasi(
            "Trekking Misool",
            "Raja Ampat, Papua Barat",
            "4.8",
            "950",
            R.drawable.trekking_misool,
            "Trekking"
        ));

        listDestinasi.add(new Destinasi(
            "Trekking Batanta",
            "Raja Ampat, Papua Barat",
            "4.8",
            "900",
            R.drawable.trekking_batanta,
            "Trekking"
        ));

        listDestinasi.add(new Destinasi(
            "Trekking Puncak Dabatan",
            "Raja Ampat, Papua Barat",
            "4.9",
            "1.0k",
            R.drawable.trekking_puncak_dabatan,
            "Trekking"
        ));

        // =========================================
        // KATEGORI SPOT FOTO
        // =========================================

        listDestinasi.add(new Destinasi(
            "Spot Foto Piaynemo",
            "Raja Ampat, Papua Barat",
            "5.0",
            "1.5k",
            R.drawable.spotfoto_piaynemo,
            "Spot Foto"
        ));

        listDestinasi.add(new Destinasi(
            "Spot Foto Wayag",
            "Raja Ampat, Papua Barat",
            "5.0",
            "1.8k",
            R.drawable.spotfoto_wayag,
            "Spot Foto"
        ));

        listDestinasi.add(new Destinasi(
            "Spot Foto Telaga Bintang",
            "Raja Ampat, Papua Barat",
            "4.9",
            "1.3k",
            R.drawable.spotfoto_telaga_bintang,
            "Spot Foto"
        ));

        listDestinasi.add(new Destinasi(
            "Spot Foto Arborek",
            "Raja Ampat, Papua Barat",
            "4.8",
            "950",
            R.drawable.spotfoto_arborek,
            "Spot Foto"
        ));

        listDestinasi.add(new Destinasi(
            "Spot Foto Pasir Timbul",
            "Raja Ampat, Papua Barat",
            "4.9",
            "1.2k",
            R.drawable.spotfoto_pasir_timbul,
            "Spot Foto"
        ));

        listDestinasi.add(new Destinasi(
            "Spot Foto Misool",
            "Raja Ampat, Papua Barat",
            "5.0",
            "1.4k",
            R.drawable.spotfoto_misool,
            "Spot Foto"
        ));

        // =========================================
        // SET ADAPTER RECYCLERVIEW
        // =========================================

        listFilter.addAll(listDestinasi);

        adapter = new DestinasiAdapter(this, listFilter);
        rvDestinasi.setAdapter(adapter);

        // WARNA KATEGORI AWAL
        ubahWarnaKategori();

        // =========================================
        // SEARCH DESTINASI
        // =========================================

        etSearchDestinasi.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(
                CharSequence s,
                int start,
                int count,
                int after) {
            }

            @Override
            public void onTextChanged(
                CharSequence s,
                int start,
                int before,
                int count) {

                keyword = s.toString().trim();
                filterDestinasi();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // =========================================
        // FILTER KATEGORI
        // =========================================

        btnKategoriSemua.setOnClickListener(v ->
            pilihKategori("Semua"));

        btnKategoriPulau.setOnClickListener(v ->
            pilihKategori("Pulau"));

        btnKategoriSnorkeling.setOnClickListener(v ->
            pilihKategori("Snorkeling"));

        btnKategoriTrekking.setOnClickListener(v ->
            pilihKategori("Trekking"));

        btnKategoriSpotFoto.setOnClickListener(v ->
            pilihKategori("Spot Foto"));

        // =========================================
        // TOMBOL FILTER
        // =========================================

        findViewById(R.id.btnFilterDestinasi)
            .setOnClickListener(v ->
                Toast.makeText(
                    this,
                    "Gunakan kategori untuk menyaring destinasi",
                    Toast.LENGTH_SHORT
                ).show()
            );

        // =========================================
        // BOTTOM NAVIGATION
        // =========================================

        findViewById(R.id.navBeranda)
            .setOnClickListener(v -> finish());

        findViewById(R.id.navDestinasi)
            .setOnClickListener(v -> {
                // Halaman Destinasi sedang aktif
            });

        findViewById(R.id.navPaketTrip)
            .setOnClickListener(v -> {

                Intent intent = new Intent(
                    DestinasiActivity.this,
                    OpenTripActivity.class
                );

                startActivity(intent);
            });

        findViewById(R.id.navPesanan)
            .setOnClickListener(v ->
                Toast.makeText(
                    this,
                    "Halaman Pesanan",
                    Toast.LENGTH_SHORT
                ).show()
            );

        findViewById(R.id.navProfil)
            .setOnClickListener(v ->
                Toast.makeText(
                    this,
                    "Halaman Profil",
                    Toast.LENGTH_SHORT
                ).show()
            );
    }

    // =========================================
    // MEMILIH KATEGORI + MENGUBAH HEADER
    // =========================================

    private void pilihKategori(String kategori) {

        kategoriAktif = kategori;

        ubahWarnaKategori();

        switch (kategori) {

            case "Semua":

                tvHeaderDestinasi.setText("Destinasi");

                tvSubHeaderDestinasi.setText(
                    "Temukan keindahan alam Raja Ampat"
                );

                tvJudulListDestinasi.setText(
                    "Destinasi Populer"
                );

                break;

            case "Pulau":

                tvHeaderDestinasi.setText("Wisata Pulau");

                tvSubHeaderDestinasi.setText(
                    "Jelajahi pulau-pulau eksotis Raja Ampat"
                );

                tvJudulListDestinasi.setText(
                    "Destinasi Pulau"
                );

                break;

            case "Snorkeling":

                tvHeaderDestinasi.setText("Wisata Snorkeling");

                tvSubHeaderDestinasi.setText(
                    "Nikmati keindahan bawah laut Raja Ampat"
                );

                tvJudulListDestinasi.setText(
                    "Destinasi Snorkeling"
                );

                break;

            case "Trekking":

                tvHeaderDestinasi.setText("Wisata Trekking");

                tvSubHeaderDestinasi.setText(
                    "Jelajahi keindahan alam dari puncak Raja Ampat"
                );

                tvJudulListDestinasi.setText(
                    "Destinasi Trekking"
                );

                break;

            case "Spot Foto":

                tvHeaderDestinasi.setText("Spot Fotografi");

                tvSubHeaderDestinasi.setText(
                    "Temukan tempat foto paling indah di Raja Ampat"
                );

                tvJudulListDestinasi.setText(
                    "Destinasi Spot Foto"
                );

                break;
        }

        filterDestinasi();
    }

    // =========================================
    // MENGUBAH WARNA KATEGORI AKTIF
    // =========================================

    private void ubahWarnaKategori() {

        TextView[] kategoriViews = {
            btnKategoriSemua,
            btnKategoriPulau,
            btnKategoriSnorkeling,
            btnKategoriTrekking,
            btnKategoriSpotFoto
        };

        String[] kategoriNama = {
            "Semua",
            "Pulau",
            "Snorkeling",
            "Trekking",
            "Spot Foto"
        };

        for (int i = 0; i < kategoriViews.length; i++) {

            if (kategoriNama[i].equals(kategoriAktif)) {

                kategoriViews[i].setBackgroundResource(
                    R.drawable.bg_kategori_aktif
                );

                kategoriViews[i].setTextColor(Color.WHITE);

            } else {

                kategoriViews[i].setBackgroundResource(
                    R.drawable.bg_kategori
                );

                kategoriViews[i].setTextColor(
                    Color.parseColor("#032344")
                );
            }
        }
    }

    // =========================================
    // SEARCH + FILTER DESTINASI
    // =========================================

    private void filterDestinasi() {

        listFilter.clear();

        for (Destinasi destinasi : listDestinasi) {

            boolean cocokKategori =
                kategoriAktif.equals("Semua") ||
                    destinasi.getKategori().equals(kategoriAktif);

            boolean cocokKeyword =
                destinasi.getNama()
                    .toLowerCase()
                    .contains(keyword.toLowerCase());

            if (cocokKategori && cocokKeyword) {

                listFilter.add(destinasi);
            }
        }

        adapter.notifyDataSetChanged();
    }
}
