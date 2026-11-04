package com.example.rajatrip;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;

import java.util.ArrayList;
import java.util.List;

public class GaleriActivity extends Activity {

    RecyclerView rvGaleri;
    List<Foto> listFoto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_galeri);

        // Tombol kembali
        TextView btnKembali = findViewById(R.id.btnKembali);

        btnKembali.setOnClickListener(v -> finish());

        // Hubungkan RecyclerView
        rvGaleri = findViewById(R.id.rvGaleri);

        // Siapkan data foto
        listFoto = new ArrayList<>();

        listFoto.add(new Foto(R.drawable.galeri_wayag));
        listFoto.add(new Foto(R.drawable.galeri_snorkeling));
        listFoto.add(new Foto(R.drawable.galeri_pantai));
        listFoto.add(new Foto(R.drawable.galeri_sunset));
        listFoto.add(new Foto(R.drawable.galeri_penyu));
        listFoto.add(new Foto(R.drawable.galeri_lagoon));
        listFoto.add(new Foto(R.drawable.galeri_ikan));
        listFoto.add(new Foto(R.drawable.galeri_pulau));

        // Atur tampilan 2 kolom
        rvGaleri.setLayoutManager(
            new GridLayoutManager(this, 2)
        );

        // Pasang Adapter
        FotoAdapter adapter = new FotoAdapter(listFoto);
        rvGaleri.setAdapter(adapter);

        rvGaleri.setNestedScrollingEnabled(false);
    }
}
