package com.example.rajatrip;

public class Fasilitas5D4N {

    private String nama;
    private int icon;
    private boolean termasuk;

    public Fasilitas5D4N(String nama, int icon, boolean termasuk) {
        this.nama = nama;
        this.icon = icon;
        this.termasuk = termasuk;
    }

    public String getNama() {
        return nama;
    }

    public int getIcon() {
        return icon;
    }

    public boolean isTermasuk() {
        return termasuk;
    }
}
