
package com.example.rajatrip;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import android.content.Intent;

public class Fasilitas4D3NActivity extends Activity {

    private RecyclerView rvFasilitasTermasuk;
    private RecyclerView rvFasilitasTidakTermasuk;

    private Fasilitas4D3NAdapter adapterTermasuk;
    private Fasilitas4D3NAdapter adapterTidakTermasuk;

    private List<Fasilitas4D3N> daftarTermasuk;
    private List<Fasilitas4D3N> daftarTidakTermasuk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fasilitas_4d3n);
        TextView tabFasilitas = findViewById(R.id.tabItinerary4D3NFasilitas);



        // HEADER
        TextView btnKembali = findViewById(R.id.btnFasilitas4D3NBack);

        btnKembali.setOnClickListener(v -> finish());

        // RECYCLERVIEW
        rvFasilitasTermasuk = findViewById(
            R.id.rvFasilitasTermasuk4D3N
        );

        rvFasilitasTidakTermasuk = findViewById(
            R.id.rvFasilitasTidakTermasuk4D3N
        );

        // DATA FASILITAS TERMASUK
        daftarTermasuk = new ArrayList<>();

        daftarTermasuk.add(new Fasilitas4D3N(
            "Kapal wisata selama trip",
            R.drawable.ic_kapal_4d3n,
            true
        ));

        daftarTermasuk.add(new Fasilitas4D3N(
            "Penginapan 3 malam",
            R.drawable.ic_penginapan_4d3n,
            true
        ));

        daftarTermasuk.add(new Fasilitas4D3N(
            "Makan 3x sehari",
            R.drawable.ic_makan_4d3n,
            true
        ));

        daftarTermasuk.add(new Fasilitas4D3N(
            "Guide lokal berpengalaman",
            R.drawable.ic_guide_4d3n,
            true
        ));

        daftarTermasuk.add(new Fasilitas4D3N(
            "Perlengkapan snorkeling",
            R.drawable.ic_snorkeling_4d3n,
            true
        ));

        daftarTermasuk.add(new Fasilitas4D3N(
            "Dokumentasi foto & video",
            R.drawable.ic_dokumentasi_4d3n,
            true
        ));

        daftarTermasuk.add(new Fasilitas4D3N(
            "Air mineral",
            R.drawable.ic_air_mineral_4d3n,
            true
        ));

        daftarTermasuk.add(new Fasilitas4D3N(
            "Tiket masuk destinasi",
            R.drawable.ic_tiket_4d3n,
            true
        ));

        daftarTermasuk.add(new Fasilitas4D3N(
            "Asuransi perjalanan",
            R.drawable.ic_asuransi_4d3n,
            true
        ));

        // DATA FASILITAS TIDAK TERMASUK
        daftarTidakTermasuk = new ArrayList<>();

        daftarTidakTermasuk.add(new Fasilitas4D3N(
            "Tiket pesawat ke Sorong",
            R.drawable.ic_pesawat_4d3n,
            false
        ));

        daftarTidakTermasuk.add(new Fasilitas4D3N(
            "Pengeluaran pribadi",
            R.drawable.ic_pengeluaran_4d3n,
            false
        ));

        daftarTidakTermasuk.add(new Fasilitas4D3N(
            "Biaya tambahan di luar paket",
            R.drawable.ic_biaya_tambahan_4d3n,
            false
        ));

        // ADAPTER FASILITAS TERMASUK
        adapterTermasuk = new Fasilitas4D3NAdapter(
            daftarTermasuk
        );

        rvFasilitasTermasuk.setLayoutManager(
            new GridLayoutManager(this, 3)
        );

        rvFasilitasTermasuk.setAdapter(adapterTermasuk);

        // ADAPTER FASILITAS TIDAK TERMASUK
        adapterTidakTermasuk = new Fasilitas4D3NAdapter(
            daftarTidakTermasuk
        );

        rvFasilitasTidakTermasuk.setLayoutManager(
            new GridLayoutManager(this, 3)
        );

        rvFasilitasTidakTermasuk.setAdapter(adapterTidakTermasuk);
    }
}
