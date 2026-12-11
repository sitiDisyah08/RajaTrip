package com.example.rajatrip;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Random;

public class InstruksiPembayaranActivity extends Activity {

    private static final long HARGA_PER_ORANG = 3500000L;
    private static final long DURASI_PEMBAYARAN = 30 * 60 * 1000L;

    // Informasi paket
    private TextView tvTimer;
    private TextView tvNamaPaket;
    private TextView tvLokasi;
    private TextView tvTanggal;
    private TextView tvPeserta;

    // Informasi pembayaran
    private TextView tvMetode;
    private TextView tvTotal;
    private TextView tvKodeUnik;
    private TextView tvTotalBayar;

    // Informasi rekening
    private TextView tvNamaBank;
    private TextView tvNomorRekening;
    private TextView tvAtasNama;
    private TextView tvJudulTransfer;

    // Tombol
    private Button btnSudahBayar;
    private Button btnBatalkan;

    // Data pesanan
    private String tripTitle;
    private String tripLocation;
    private String tanggal;
    private String metode;
    private String penyedia;

    private int jumlahPeserta;
    private int kodeUnik;

    private long totalPembayaran;

    private CountDownTimer countDownTimer;

    private final NumberFormat rupiah =
            NumberFormat.getNumberInstance(new Locale("id", "ID"));

    // ==========================================
    // ON CREATE
    // ==========================================

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_instruksi_pembayaran);

        bindViews();
        ambilDataPesanan();
        tampilkanData();
        aturInstruksiMetode();
        mulaiHitungMundur();

        // Tombol kembali
        findViewById(R.id.btnKembaliInstruksi)
                .setOnClickListener(v -> finish());

        // Tombol saya sudah bayar
        btnSudahBayar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    InstruksiPembayaranActivity.this,
                    KonfirmasiPembayaranActivity.class
            );

            intent.putExtra("trip_title", tripTitle);
            intent.putExtra("trip_location", tripLocation);
            intent.putExtra("tanggal_pesanan", tanggal);
            intent.putExtra("jumlah_peserta", jumlahPeserta);
            intent.putExtra("metode_pembayaran", metode);
            intent.putExtra("penyedia_pembayaran", penyedia);
            intent.putExtra("total_pembayaran", totalPembayaran);
            intent.putExtra("kode_unik", kodeUnik);

            startActivity(intent);

            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
        });

        // Tombol batalkan pesanan
        btnBatalkan.setOnClickListener(v -> {

            if (countDownTimer != null) {
                countDownTimer.cancel();
            }

            Toast.makeText(
                    this,
                    "Pesanan dibatalkan",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
        });
    }

    // ==========================================
    // INISIALISASI VIEW
    // ==========================================

    private void bindViews() {

        tvTimer = findViewById(R.id.tvTimerPembayaran);

        tvNamaPaket = findViewById(R.id.tvNamaPaketInstruksi);
        tvLokasi = findViewById(R.id.tvLokasiInstruksi);
        tvTanggal = findViewById(R.id.tvTanggalInstruksi);
        tvPeserta = findViewById(R.id.tvPesertaInstruksi);

        tvMetode = findViewById(R.id.tvMetodeInstruksi);
        tvTotal = findViewById(R.id.tvTotalInstruksi);
        tvKodeUnik = findViewById(R.id.tvKodeUnik);
        tvTotalBayar = findViewById(R.id.tvTotalHarusDibayar);

        tvNamaBank = findViewById(R.id.tvNamaBankInstruksi);
        tvNomorRekening = findViewById(R.id.tvNomorRekeningInstruksi);
        tvAtasNama = findViewById(R.id.tvAtasNamaInstruksi);
        tvJudulTransfer = findViewById(R.id.tvJudulTransfer);

        btnSudahBayar = findViewById(R.id.btnSayaSudahBayar);
        btnBatalkan = findViewById(R.id.btnBatalkanPesanan);
    }

    // ==========================================
    // AMBIL DATA PESANAN
    // ==========================================

    private void ambilDataPesanan() {

        Intent intent = getIntent();

        tripTitle = intent.getStringExtra("trip_title");
        tripLocation = intent.getStringExtra("trip_location");
        tanggal = intent.getStringExtra("tanggal_pesanan");

        jumlahPeserta = intent.getIntExtra(
                "jumlah_peserta", 5
        );

        metode = intent.getStringExtra("metode_pembayaran");
        penyedia = intent.getStringExtra("penyedia_pembayaran");

        if (tripTitle == null) {
            tripTitle = "Open Trip Raja Ampat 3D2N";
        }

        if (tripLocation == null) {
            tripLocation = "Raja Ampat, Papua Barat";
        }

        if (tanggal == null) {
            tanggal = "Belum dipilih";
        }

        if (jumlahPeserta < 5) {
            jumlahPeserta = 5;
        }

        if (metode == null) {
            metode = "Bank Transfer";
        }

        if (penyedia == null || penyedia.trim().isEmpty()) {

            if (metode.equals("E-Wallet")) {
                penyedia = "GoPay";
            } else if (metode.equals("QRIS")) {
                penyedia = "QRIS";
            } else {
                penyedia = "BCA";
            }
        }

        // Kode unik untuk simulasi
        kodeUnik = new Random().nextInt(900) + 100;

        long hargaPaket = HARGA_PER_ORANG * jumlahPeserta;

        totalPembayaran = hargaPaket + kodeUnik;
    }

    // ==========================================
    // TAMPILKAN INFORMASI PESANAN
    // ==========================================

    private void tampilkanData() {

        tvNamaPaket.setText(tripTitle);

        tvLokasi.setText("⌖  " + tripLocation);

        tvTanggal.setText("▦  " + tanggal);

        tvPeserta.setText("♟  " + jumlahPeserta + " Orang");

        tvMetode.setText(metode + " – " + penyedia);

        long hargaPaket = HARGA_PER_ORANG * jumlahPeserta;

        tvTotal.setText(
                "Rp " + rupiah.format(hargaPaket)
        );

        tvKodeUnik.setText(
                String.valueOf(kodeUnik)
        );

        tvTotalBayar.setText(
                "Rp " + rupiah.format(totalPembayaran)
        );
    }

    // ==========================================
    // INSTRUKSI PEMBAYARAN
    // ==========================================

    private void aturInstruksiMetode() {

        if (metode.equals("Bank Transfer")) {

            tvJudulTransfer.setText(
                    "Transfer ke Rekening " + penyedia
            );

            if (penyedia.equalsIgnoreCase("BNI")) {

                tvNamaBank.setText("BNI (Bank Negara Indonesia)");
                tvNomorRekening.setText("9876543210");

            } else if (penyedia.equalsIgnoreCase("BRI")) {

                tvNamaBank.setText("BRI (Bank Rakyat Indonesia)");
                tvNomorRekening.setText("1122334455");

            } else if (penyedia.equalsIgnoreCase("Mandiri")) {

                tvNamaBank.setText("Mandiri (Bank Mandiri)");
                tvNomorRekening.setText("14455667788");

            } else {

                tvNamaBank.setText("BCA (Bank Central Asia)");
                tvNomorRekening.setText("1234567890");
            }

            tvAtasNama.setText("RajaTrip Tour & Travel");

        } else {

            tvJudulTransfer.setText(
                    "Instruksi " + metode
            );

            tvNamaBank.setText(
                    "Metode pembayaran: " + metode
            );

            tvNomorRekening.setText(
                    "Ikuti instruksi pembayaran pada aplikasi " + penyedia
            );

            tvAtasNama.setText(
                    "Pastikan nominal pembayaran sesuai sebelum menyelesaikan transaksi."
            );
        }
    }

    // ==========================================
    // COUNTDOWN PEMBAYARAN
    // ==========================================

    private void mulaiHitungMundur() {

        countDownTimer = new CountDownTimer(
                DURASI_PEMBAYARAN,
                1000
        ) {

            @Override
            public void onTick(long millisUntilFinished) {

                long menit = millisUntilFinished / 60000;

                long detik = (millisUntilFinished % 60000) / 1000;

                tvTimer.setText(
                        String.format(
                                Locale.getDefault(),
                                "Selesaikan pembayaran dalam\n%02d menit %02d detik",
                                menit,
                                detik
                        )
                );
            }

            @Override
            public void onFinish() {

                tvTimer.setText(
                        "Waktu pembayaran telah berakhir"
                );

                btnSudahBayar.setEnabled(false);

                Toast.makeText(
                        InstruksiPembayaranActivity.this,
                        "Waktu pembayaran telah habis.",
                        Toast.LENGTH_LONG
                ).show();
            }
        }.start();
    }

    // ==========================================
    // HENTIKAN COUNTDOWN
    // ==========================================

    @Override
    protected void onDestroy() {

        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        super.onDestroy();
    }
}
