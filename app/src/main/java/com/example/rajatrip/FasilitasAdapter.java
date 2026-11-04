package com.example.rajatrip;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class FasilitasAdapter extends RecyclerView.Adapter<FasilitasAdapter.ViewHolder> {

    private List<Fasilitas> listFasilitas;
    private boolean tidakTermasuk;

    public FasilitasAdapter(List<Fasilitas> listFasilitas,
                            boolean tidakTermasuk) {
        this.listFasilitas = listFasilitas;
        this.tidakTermasuk = tidakTermasuk;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_fasilitas, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Fasilitas fasilitas = listFasilitas.get(position);

        holder.txtIcon.setText(fasilitas.getIcon());
        holder.txtNama.setText(fasilitas.getNama());

        if (tidakTermasuk) {
            holder.txtIcon.setTextColor(Color.parseColor("#E34C43"));
            holder.txtNama.setTextColor(Color.parseColor("#E34C43"));
        } else {
            holder.txtIcon.setTextColor(Color.parseColor("#07545E"));
            holder.txtNama.setTextColor(Color.parseColor("#344B55"));
        }
    }

    @Override
    public int getItemCount() {
        return listFasilitas.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtIcon, txtNama;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtIcon = itemView.findViewById(R.id.txtIcon);
            txtNama = itemView.findViewById(R.id.txtNama);
        }
    }
}
