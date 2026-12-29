
package com.example.rajatrip;

public class Destinasi {

    private String nama;
    private String lokasi;
    private String rating;
    private String jumlahUlasan;
    private int gambar;
    private String kategori;
    private boolean favorit;

    public Destinasi(String nama, String lokasi, String rating,
                     String jumlahUlasan, int gambar, String kategori) {
        this.nama = nama;
        this.lokasi = lokasi;
        this.rating = rating;
        this.jumlahUlasan = jumlahUlasan;
        this.gambar = gambar;
        this.kategori = kategori;
        this.favorit = false;
    }

    public String getNama() {
        return nama;
    }

    public String getLokasi() {
        return lokasi;
    }

    public String getRating() {
        return rating;
    }

    public String getJumlahUlasan() {
        return jumlahUlasan;
    }

    public int getGambar() {
        return gambar;
    }

    public String getKategori() {
        return kategori;
    }

    public boolean isFavorit() {
        return favorit;
    }

    public void setFavorit(boolean favorit) {
        this.favorit = favorit;
    }
}
