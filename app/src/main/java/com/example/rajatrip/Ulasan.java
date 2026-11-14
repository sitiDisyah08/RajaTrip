
package com.example.rajatrip;

public class Ulasan {
    String nama;
    String tanggal;
    String komentar;
    String inisial;
    int rating;
    int[] foto;

    public Ulasan(String nama, String tanggal, String komentar,
                  String inisial, int rating, int[] foto) {
        this.nama = nama;
        this.tanggal = tanggal;
        this.komentar = komentar;
        this.inisial = inisial;
        this.rating = rating;
        this.foto = foto;
    }
}
