package com.example.rajatrip;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class DestinasiAdapter extends RecyclerView.Adapter<DestinasiAdapter.DestinasiViewHolder> {

    private Context context;
    private ArrayList<Destinasi> listDestinasi;

    public DestinasiAdapter(Context context, ArrayList<Destinasi> listDestinasi) {
        this.context = context;
        this.listDestinasi = listDestinasi;
    }

    @NonNull
    @Override
    public DestinasiViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
            .inflate(R.layout.item_destinasi, parent, false);

        return new DestinasiViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DestinasiViewHolder holder, int position) {
        Destinasi destinasi = listDestinasi.get(position);

        holder.tvNamaDestinasi.setText(destinasi.getNama());
        holder.tvLokasiDestinasi.setText(destinasi.getLokasi());
        holder.tvRatingDestinasi.setText(
            destinasi.getRating() + " (" + destinasi.getJumlahUlasan() + " ulasan)"
        );

        holder.imageDestinasi.setImageResource(destinasi.getGambar());

        if (destinasi.isFavorit()) {
            holder.btnFavoritDestinasi.setText("♥");
            holder.btnFavoritDestinasi.setTextColor(0xFFFF5252);
        } else {
            holder.btnFavoritDestinasi.setText("♡");
            holder.btnFavoritDestinasi.setTextColor(0xFFFFFFFF);
        }

        holder.btnFavoritDestinasi.setOnClickListener(v -> {
            boolean statusFavorit = !destinasi.isFavorit();
            destinasi.setFavorit(statusFavorit);

            if (statusFavorit) {
                holder.btnFavoritDestinasi.setText("♥");
                holder.btnFavoritDestinasi.setTextColor(0xFFFF5252);

                Toast.makeText(context,
                    "Ditambahkan ke favorit",
                    Toast.LENGTH_SHORT).show();
            } else {
                holder.btnFavoritDestinasi.setText("♡");
                holder.btnFavoritDestinasi.setTextColor(0xFFFFFFFF);

                Toast.makeText(context,
                    "Dihapus dari favorit",
                    Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return listDestinasi.size();
    }

    public static class DestinasiViewHolder extends RecyclerView.ViewHolder {

        ImageView imageDestinasi;
        TextView tvNamaDestinasi;
        TextView tvLokasiDestinasi;
        TextView tvRatingDestinasi;
        TextView btnFavoritDestinasi;

        public DestinasiViewHolder(@NonNull View itemView) {
            super(itemView);

            imageDestinasi = itemView.findViewById(R.id.imageDestinasi);
            tvNamaDestinasi = itemView.findViewById(R.id.tvNamaDestinasi);
            tvLokasiDestinasi = itemView.findViewById(R.id.tvLokasiDestinasi);
            tvRatingDestinasi = itemView.findViewById(R.id.tvRatingDestinasi);
            btnFavoritDestinasi = itemView.findViewById(R.id.btnFavoritDestinasi);
        }
    }
}
