
package com.example.rajatrip;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class Fasilitas4D3NAdapter extends RecyclerView.Adapter<Fasilitas4D3NAdapter.FasilitasViewHolder> {

    private final List<Fasilitas4D3N> daftarFasilitas;

    public Fasilitas4D3NAdapter(List<Fasilitas4D3N> daftarFasilitas) {
        this.daftarFasilitas = daftarFasilitas;
    }

    @NonNull
    @Override
    public FasilitasViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_fasilitas_4d3n, parent, false);

        return new FasilitasViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FasilitasViewHolder holder, int position) {
        Fasilitas4D3N fasilitas = daftarFasilitas.get(position);

        holder.tvNamaFasilitas.setText(fasilitas.getNama());
        holder.ivIconFasilitas.setImageResource(fasilitas.getIcon());
    }

    @Override
    public int getItemCount() {
        return daftarFasilitas.size();
    }

    public static class FasilitasViewHolder extends RecyclerView.ViewHolder {

        ImageView ivIconFasilitas;
        TextView tvNamaFasilitas;

        public FasilitasViewHolder(@NonNull View itemView) {
            super(itemView);

            ivIconFasilitas = itemView.findViewById(R.id.ivIconFasilitas4D3N);
            tvNamaFasilitas = itemView.findViewById(R.id.tvNamaFasilitas4D3N);
        }
    }
}
