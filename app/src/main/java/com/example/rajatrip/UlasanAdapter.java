package com.example.rajatrip;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class UlasanAdapter extends RecyclerView.Adapter<UlasanAdapter.ViewHolder> {

    private ArrayList<Ulasan> daftarUlasan;

    public UlasanAdapter(ArrayList<Ulasan> daftarUlasan) {
        this.daftarUlasan = daftarUlasan;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtInisial, txtNama, txtTanggal, txtRating, txtKomentar;
        LinearLayout layoutFoto;

        public ViewHolder(View itemView) {
            super(itemView);
            txtInisial = itemView.findViewById(R.id.txtInisial);
            txtNama = itemView.findViewById(R.id.txtNama);
            txtTanggal = itemView.findViewById(R.id.txtTanggal);
            txtRating = itemView.findViewById(R.id.txtRating);
            txtKomentar = itemView.findViewById(R.id.txtKomentar);
            layoutFoto = itemView.findViewById(R.id.layoutFotoUlasan);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_ulasan, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Ulasan ulasan = daftarUlasan.get(position);

        holder.txtInisial.setText(ulasan.inisial);
        holder.txtNama.setText(ulasan.nama);
        holder.txtTanggal.setText(ulasan.tanggal);
        holder.txtKomentar.setText(ulasan.komentar);

        String bintang = "";
        for (int i = 0; i < 5; i++) {
            bintang += i < ulasan.rating ? "★" : "☆";
        }
        holder.txtRating.setText(bintang);

        holder.layoutFoto.removeAllViews();

        if (ulasan.foto != null) {
            for (int gambar : ulasan.foto) {
                ImageView imageView = new ImageView(holder.itemView.getContext());

                LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(0, 100, 1);
                params.setMargins(0, 0, 8, 0);

                imageView.setLayoutParams(params);
                imageView.setImageResource(gambar);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);

                holder.layoutFoto.addView(imageView);
            }
        }
    }

    @Override
    public int getItemCount() {
        return daftarUlasan.size();
    }
}
