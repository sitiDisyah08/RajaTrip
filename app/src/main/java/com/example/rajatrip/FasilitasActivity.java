package com.example.rajatrip;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;

import java.util.ArrayList;
import java.util.List;

public class FasilitasActivity extends Activity {

    RecyclerView rvFasilitasTermasuk;
    RecyclerView rvFasilitasTidakTermasuk;

    List<Fasilitas> listTermasuk;
    List<Fasilitas> listTidakTermasuk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_fasilitas);

        TextView btnKembali = findViewById(R.id.btnKembali);

        if (btnKembali != null) {
            btnKembali.setOnClickListener(v -> finish());
        }

        // Hubungkan RecyclerView
        rvFasilitasTermasuk = findViewById(R.id.rvFasilitasTermasuk);
        rvFasilitasTidakTermasuk = findViewById(R.id.rvFasilitasTidakTermasuk);

        // Siapkan data
        listTermasuk = new ArrayList<>();
        listTidakTermasuk = new ArrayList<>();

        // DATA FASILITAS TERMASUK
        listTermasuk.add(new Fasilitas("♟", "Kapal wisata\nselama trip"));
        listTermasuk.add(new Fasilitas("⌂", "Penginapan\n2 malam"));
        listTermasuk.add(new Fasilitas("♨", "Makan 3x\nsehari"));
        listTermasuk.add(new Fasilitas("♙", "Pemandu wisata"));
        listTermasuk.add(new Fasilitas("◈", "Peralatan\nsnorkeling"));
        listTermasuk.add(new Fasilitas("▣", "Dokumentasi"));
        listTermasuk.add(new Fasilitas("♧", "Air mineral"));
        listTermasuk.add(new Fasilitas("▤", "Tiket masuk\nwisata"));
        listTermasuk.add(new Fasilitas("♡", "Asuransi"));

        // DATA FASILITAS TIDAK TERMASUK
        listTidakTermasuk.add(new Fasilitas("✈", "Tiket pesawat\nke Sorong"));
        listTidakTermasuk.add(new Fasilitas("▣", "Pengeluaran\npribadi"));
        listTidakTermasuk.add(new Fasilitas("▤", "Biaya tambahan\ndi luar paket"));

        // Tampilkan fasilitas termasuk
        rvFasilitasTermasuk.setLayoutManager(
            new GridLayoutManager(this, 3));

        rvFasilitasTermasuk.setAdapter(
            new FasilitasAdapter(listTermasuk, false));

        // Tampilkan fasilitas tidak termasuk
        rvFasilitasTidakTermasuk.setLayoutManager(
            new GridLayoutManager(this, 3));

        rvFasilitasTidakTermasuk.setAdapter(
            new FasilitasAdapter(listTidakTermasuk, true));
    }
}
