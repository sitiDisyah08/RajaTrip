package com.example.rajatrip;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class Galeri4D3NActivity extends Activity {

    private RecyclerView rvGaleri4D3N;
    private Galeri4D3NAdapter adapterGaleri;
    private List<Galeri4D3N> daftarGaleri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_galeri_4d3n);

        // HEADER
        TextView btnKembali = findViewById(R.id.btnGaleri4D3NBack);
        btnKembali.setOnClickListener(v -> finish());

        // RECYCLERVIEW
        rvGaleri4D3N = findViewById(R.id.rvGaleri4D3N);
        rvGaleri4D3N.setLayoutManager(new GridLayoutManager(this, 2));

        // DATA GALERI
        daftarGaleri = new ArrayList<>();

        daftarGaleri.add(new Galeri4D3N(R.drawable.galeri_wayag));
        daftarGaleri.add(new Galeri4D3N(R.drawable.galeri_lagoon));
        daftarGaleri.add(new Galeri4D3N(R.drawable.galeri_pantai));
        daftarGaleri.add(new Galeri4D3N(R.drawable.galeri_penyu));
        daftarGaleri.add(new Galeri4D3N(R.drawable.galeri_pulau));
        daftarGaleri.add(new Galeri4D3N(R.drawable.galeri_snorkeling));
        daftarGaleri.add(new Galeri4D3N(R.drawable.galeri_ikan));
        daftarGaleri.add(new Galeri4D3N(R.drawable.galeri_sunset));

        // ADAPTER
        adapterGaleri = new Galeri4D3NAdapter(daftarGaleri);
        rvGaleri4D3N.setAdapter(adapterGaleri);
    }
}
