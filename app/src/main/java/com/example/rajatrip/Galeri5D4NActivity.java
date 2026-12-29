package com.example.rajatrip;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class Galeri5D4NActivity extends Activity {

    private RecyclerView rvGaleri5D4N;
    private Galeri5D4NAdapter adapterGaleri;
    private List<Galeri5D4N> daftarGaleri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_galeri_5d4n);

        // HEADER
        TextView btnKembali =
            findViewById(R.id.btnGaleri5D4NBack);

        btnKembali.setOnClickListener(v -> finish());

        // RECYCLERVIEW
        rvGaleri5D4N =
            findViewById(R.id.rvGaleri5D4N);

        rvGaleri5D4N.setLayoutManager(
            new GridLayoutManager(this, 2)
        );

        // DATA GALERI
        daftarGaleri = new ArrayList<>();

        daftarGaleri.add(
            new Galeri5D4N(R.drawable.galeri_wayag)
        );

        daftarGaleri.add(
            new Galeri5D4N(R.drawable.galeri_lagoon)
        );

        daftarGaleri.add(
            new Galeri5D4N(R.drawable.galeri_pantai)
        );

        daftarGaleri.add(
            new Galeri5D4N(R.drawable.galeri_penyu)
        );

        daftarGaleri.add(
            new Galeri5D4N(R.drawable.galeri_pulau)
        );

        daftarGaleri.add(
            new Galeri5D4N(R.drawable.galeri_snorkeling)
        );

        daftarGaleri.add(
            new Galeri5D4N(R.drawable.galeri_ikan)
        );

        daftarGaleri.add(
            new Galeri5D4N(R.drawable.galeri_sunset)
        );

        // ADAPTER
        adapterGaleri =
            new Galeri5D4NAdapter(daftarGaleri);

        rvGaleri5D4N.setAdapter(adapterGaleri);
    }
}
