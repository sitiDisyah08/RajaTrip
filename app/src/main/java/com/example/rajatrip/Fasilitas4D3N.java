
package com.example.rajatrip;

public class Fasilitas4D3N {

    private String nama;
    private int icon;
    private boolean termasuk;

    public Fasilitas4D3N(String nama, int icon, boolean termasuk) {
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
