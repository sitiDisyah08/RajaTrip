package com.example.rajatrip;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.text.NumberFormat;
import java.util.Locale;

public class KonfirmasiPembayaranActivity extends Activity {

    // ==========================================
    // INFORMASI PESANAN
    // ==========================================

    private TextView tvNamaPaket;
    private TextView tvLokasi;
    private TextView tvTanggal;
    private TextView tvPeserta;

    // ==========================================
    // INFORMASI PEMBAYARAN
    // ==========================================

    private TextView tvMetodeKonfirmasi;
    private TextView tvTotalKonfirmasi;
    private TextView tvStatusKonfirmasi;

    // ==========================================
    // TOMBOL
    // ==========================================

    private Button btnLihatPesanan;
    private Button btnKembaliBeranda;

    // ==========================================
    // FORMAT RUPIAH
    // ==========================================

    private final NumberFormat rupiah =
            NumberFormat.getNumberInstance(
                    new Locale("id", "ID")
            );

    // ==========================================
    // ON CREATE
    // ==========================================

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_konfirmasi_pembayaran);

        // Inisialisasi komponen
        inisialisasiView();

        // Ambil data pembayaran
        tampilkanDataKonfirmasi();

        // Atur tombol
        aturTombol();
    }

    // ==========================================
    // INISIALISASI VIEW
    // ==========================================

    private void inisialisasiView() {

        tvNamaPaket = findViewById(
                R.id.tvNamaPaketKonfirmasi
        );

        tvLokasi = findViewById(
                R.id.tvLokasiKonfirmasi
        );

        tvTanggal = findViewById(
                R.id.tvTanggalKonfirmasi
        );

        tvPeserta = findViewById(
                R.id.tvPesertaKonfirmasi
        );

        tvMetodeKonfirmasi = findViewById(
                R.id.tvMetodeKonfirmasi
        );

        tvTotalKonfirmasi = findViewById(
                R.id.tvTotalKonfirmasi
        );

        tvStatusKonfirmasi = findViewById(
                R.id.tvStatusKonfirmasi
        );

        btnLihatPesanan = findViewById(
                R.id.btnLihatPesananSaya
        );

        btnKembaliBeranda = findViewById(
                R.id.btnKembaliBeranda
        );
    }

    // ==========================================
    // TAMPILKAN DATA KONFIRMASI
    // ==========================================

    private void tampilkanDataKonfirmasi() {

        Intent intent = getIntent();

        String nama = intent.getStringExtra(
                "trip_title"
        );

        String lokasi = intent.getStringExtra(
                "trip_location"
        );

        String tanggal = intent.getStringExtra(
                "tanggal_pesanan"
        );

        int peserta = intent.getIntExtra(
                "jumlah_peserta",
                5
        );

        String metode = intent.getStringExtra(
                "metode_pembayaran"
        );

        String penyedia = intent.getStringExtra(
                "penyedia_pembayaran"
        );

        long total = intent.getLongExtra(
                "total_pembayaran",
                0L
        );

        // Tampilkan nama paket
        tvNamaPaket.setText(
                nama != null
                        ? nama
                        : "Open Trip Raja Ampat 3D2N"
        );

        // Tampilkan lokasi
        tvLokasi.setText(
                "⌖  " + (
                        lokasi != null
                                ? lokasi
                                : "Raja Ampat, Papua Barat"
                )
        );

        // Tampilkan tanggal
        tvTanggal.setText(
                "▦  " + (
                        tanggal != null
                                ? tanggal
                                : "Belum dipilih"
                )
        );

        // Tampilkan jumlah peserta
        tvPeserta.setText(
                "♟  " + peserta + " Orang"
        );

        // Tampilkan metode pembayaran
        String informasiMetode =
                metode != null
                        ? metode
                        : "Bank Transfer";

        if (penyedia != null && !penyedia.trim().isEmpty()) {
            informasiMetode += " (" + penyedia + ")";
        }

        tvMetodeKonfirmasi.setText(
                informasiMetode
        );

        // Tampilkan total pembayaran
        tvTotalKonfirmasi.setText(
                "Rp " + rupiah.format(total)
        );

        // Status simulasi
        tvStatusKonfirmasi.setText(
                "Simulasi berhasil"
        );
    }

    // ==========================================
    // ATUR TOMBOL
    // ==========================================

    private void aturTombol() {

        // Tombol Lihat Pesanan Saya
        btnLihatPesanan.setOnClickListener(v -> {

            Intent intent = new Intent(
                    KonfirmasiPembayaranActivity.this,
                    PesananSayaActivity.class
            );

            startActivity(intent);
        });

        // Tombol Kembali ke Beranda
        btnKembaliBeranda.setOnClickListener(v -> {

            Intent intent = new Intent(
                    KonfirmasiPembayaranActivity.this,
                    MainActivity.class
            );

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP
                            | Intent.FLAG_ACTIVITY_NEW_TASK
            );

            startActivity(intent);

            finish();
        });
    }
}
