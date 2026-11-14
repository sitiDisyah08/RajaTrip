package com.example.rajatrip;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class UlasanActivity extends Activity {

    RecyclerView rvUlasan;
    ArrayList<Ulasan> daftarUlasan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ulasan);

        TextView btnKembali = findViewById(R.id.btnKembali);
        rvUlasan = findViewById(R.id.rvUlasan);

        btnKembali.setOnClickListener(v -> finish());

        daftarUlasan = new ArrayList<>();

        daftarUlasan.add(new Ulasan(
            "Andi Pratama",
            "12 Juni 2025",
            "Trip yang sangat menyenangkan! Pemandu ramah, jadwal sesuai, dan spot-spot di Raja Ampat benar-benar luar biasa. Recommended!",
            "AP",
            5,
            new int[]{
                R.drawable.galeri_wayag,
                R.drawable.galeri_snorkeling,
                R.drawable.galeri_pantai
            }
        ));

        daftarUlasan.add(new Ulasan(
            "Siti Rahma",
            "5 Juni 2025",
            "Pemandangannya indah banget, airnya jernih, dan pelayanannya memuaskan. Pokoknya wajib ikut lagi!",
            "SR",
            5,
            new int[]{}
        ));

        daftarUlasan.add(new Ulasan(
            "Dimas Saputra",
            "28 Mei 2025",
            "Secara keseluruhan sangat bagus. Hanya saja waktu di beberapa spot terasa agak singkat. Semoga ke depannya bisa lebih fleksibel.",
            "DS",
            4,
            new int[]{}
        ));

        rvUlasan.setLayoutManager(new LinearLayoutManager(this));
        rvUlasan.setAdapter(new UlasanAdapter(daftarUlasan));
        rvUlasan.setNestedScrollingEnabled(false);
    }
}
