package com.example.rajatrip;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class Galeri5D4NAdapter
    extends RecyclerView.Adapter<Galeri5D4NAdapter.GaleriViewHolder> {

    private final List<Galeri5D4N> daftarGaleri;

    public Galeri5D4NAdapter(List<Galeri5D4N> daftarGaleri) {
        this.daftarGaleri = daftarGaleri;
    }

    @NonNull
    @Override
    public GaleriViewHolder onCreateViewHolder(
        @NonNull ViewGroup parent,
        int viewType
    ) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(
                R.layout.item_galeri_5d4n,
                parent,
                false
            );

        return new GaleriViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
        @NonNull GaleriViewHolder holder,
        int position
    ) {
        Galeri5D4N galeri =
            daftarGaleri.get(position);

        holder.ivGaleri.setImageResource(
            galeri.getGambar()
        );
    }

    @Override
    public int getItemCount() {
        return daftarGaleri.size();
    }

    public static class GaleriViewHolder
        extends RecyclerView.ViewHolder {

        ImageView ivGaleri;

        public GaleriViewHolder(
            @NonNull View itemView
        ) {
            super(itemView);

            ivGaleri =
                itemView.findViewById(
                    R.id.ivGaleri5D4N
                );
        }
    }
}
