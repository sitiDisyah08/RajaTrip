package com.example.rajatrip;

public class Ulasan4D3N {

    private String nama;
    private String tanggal;
    private String inisial;
    private float rating;
    private String komentar;

    public Ulasan4D3N(String nama, String tanggal, String inisial,
                      float rating, String komentar) {
        this.nama = nama;
        this.tanggal = tanggal;
        this.inisial = inisial;
        this.rating = rating;
        this.komentar = komentar;
    }

    public String getNama() {
        return nama;
    }

    public String getTanggal() {
        return tanggal;
    }

    public String getInisial() {
        return inisial;
    }

    public float getRating() {
        return rating;
    }

    public String getKomentar() {
        return komentar;
    }
}

