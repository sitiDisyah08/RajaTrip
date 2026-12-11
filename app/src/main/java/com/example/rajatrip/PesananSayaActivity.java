package com.example.rajatrip;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class PesananSayaActivity extends Activity {

    // ==========================================
    // KOMPONEN UTAMA
    // ==========================================

    private LinearLayout containerFilter;
    private LinearLayout containerPesanan;

    private final List<DataPesanan> daftarPesanan =
            new ArrayList<>();

    private String filterAktif = "Semua";

    private final String[] daftarFilter = {
            "Semua",
            "Menunggu Pembayaran",
            "Diproses",
            "Lunas",
            "Selesai"
    };

    // ==========================================
    // WARNA
    // ==========================================

    private final int HIJAU = Color.rgb(0, 91, 89);
    private final int PUTIH = Color.WHITE;
    private final int TEKS = Color.rgb(16, 24, 40);
    private final int ABU = Color.rgb(71, 84, 103);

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

        setContentView(R.layout.activity_pesanan_saya);

        containerFilter = findViewById(
                R.id.containerFilterPesanan
        );

        containerPesanan = findViewById(
                R.id.containerDaftarPesanan
        );

        findViewById(R.id.btnKembaliPesanan)
                .setOnClickListener(v -> finish());

        isiDataContoh();
        tampilkanFilter();
        tampilkanPesanan();
    }

    // ==========================================
    // DATA CONTOH PESANAN
    // ==========================================

    private void isiDataContoh() {

        daftarPesanan.clear();

        daftarPesanan.add(new DataPesanan(
                "Open Trip Raja Ampat 3D2N",
                "Raja Ampat, Papua Barat",
                "Jum, 12 Jul 2025",
                "5 Jul 2025, 10:24 WIB",
                2,
                7000000L,
                "Lunas"
        ));

        daftarPesanan.add(new DataPesanan(
                "Open Trip Raja Ampat 3D2N",
                "Raja Ampat, Papua Barat",
                "Jum, 26 Jul 2025",
                "20 Jul 2025, 14:15 WIB",
                2,
                7000000L,
                "Diproses"
        ));

        daftarPesanan.add(new DataPesanan(
                "Open Trip Raja Ampat 3D2N",
                "Raja Ampat, Papua Barat",
                "Jum, 2 Agu 2025",
                "28 Jul 2025, 09:30 WIB",
                2,
                7000000L,
                "Dibatalkan"
        ));
    }

    // ==========================================
    // FILTER PESANAN
    // ==========================================

    private void tampilkanFilter() {

        containerFilter.removeAllViews();

        for (String filter : daftarFilter) {

            TextView tombolFilter = new TextView(this);

            tombolFilter.setText(filter);
            tombolFilter.setTextSize(14);
            tombolFilter.setTypeface(null, Typeface.BOLD);
            tombolFilter.setGravity(Gravity.CENTER);
            tombolFilter.setPadding(
                    dp(18),
                    dp(12),
                    dp(18),
                    dp(12)
            );

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.WRAP_CONTENT,
                            dp(48)
                    );

            params.setMargins(dp(5), 0, dp(5), 0);

            tombolFilter.setLayoutParams(params);

            boolean aktif = filter.equals(filterAktif);

            tombolFilter.setTextColor(
                    aktif ? PUTIH : HIJAU
            );

            tombolFilter.setBackground(
                    buatBackground(
                            aktif ? HIJAU : PUTIH,
                            dp(25)
                    )
            );

            tombolFilter.setElevation(dp(2));

            tombolFilter.setOnClickListener(v -> {

                filterAktif = filter;

                tampilkanFilter();
                tampilkanPesanan();
            });

            containerFilter.addView(tombolFilter);
        }
    }

    // ==========================================
    // TAMPILKAN DAFTAR PESANAN
    // ==========================================

    private void tampilkanPesanan() {

        containerPesanan.removeAllViews();

        int jumlahTampil = 0;

        for (DataPesanan pesanan : daftarPesanan) {

            if (filterAktif.equals("Semua")
                    || pesanan.status.equals(filterAktif)) {

                containerPesanan.addView(
                        buatKartuPesanan(pesanan)
                );

                jumlahTampil++;
            }
        }

        if (jumlahTampil == 0) {

            TextView kosong = new TextView(this);

            kosong.setText(
                    "Belum ada pesanan pada kategori ini."
            );

            kosong.setTextSize(15);
            kosong.setTextColor(ABU);
            kosong.setGravity(Gravity.CENTER);
            kosong.setPadding(
                    dp(20),
                    dp(50),
                    dp(20),
                    dp(50)
            );

            containerPesanan.addView(kosong);
        }
    }

    // ==========================================
    // KARTU PESANAN
    // ==========================================

    private View buatKartuPesanan(DataPesanan data) {

        LinearLayout kartu = new LinearLayout(this);

        kartu.setOrientation(LinearLayout.VERTICAL);

        kartu.setPadding(
                dp(14),
                dp(14),
                dp(14),
                dp(14)
        );

        kartu.setBackground(
                buatBackground(PUTIH, dp(20))
        );

        kartu.setElevation(dp(3));

        LinearLayout.LayoutParams kartuParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        kartuParams.setMargins(
                0,
                dp(8),
                0,
                dp(12)
        );

        kartu.setLayoutParams(kartuParams);

        // ======================================
        // INFORMASI PAKET
        // ======================================

        LinearLayout bagianAtas = new LinearLayout(this);

        bagianAtas.setOrientation(
                LinearLayout.HORIZONTAL
        );

        bagianAtas.setGravity(Gravity.TOP);

        // Gambar paket
        ImageView gambar = new ImageView(this);

        gambar.setImageResource(R.drawable.raja_ampat2);

        gambar.setScaleType(
                ImageView.ScaleType.CENTER_CROP
        );

        gambar.setBackground(
                buatBackground(PUTIH, dp(14))
        );

        gambar.setClipToOutline(true);

        LinearLayout.LayoutParams gambarParams =
                new LinearLayout.LayoutParams(
                        dp(105),
                        dp(112)
                );

        gambar.setLayoutParams(gambarParams);

        // Informasi sebelah gambar
        LinearLayout informasi = new LinearLayout(this);

        informasi.setOrientation(
                LinearLayout.VERTICAL
        );

        informasi.setPadding(
                dp(12),
                0,
                0,
                0
        );

        informasi.setLayoutParams(
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1
                )
        );

        // Nama paket
        informasi.addView(
                teks(data.nama, 16, TEKS, true)
        );

        // Lokasi
        informasi.addView(
                teks("📍  " + data.lokasi, 12, ABU, false)
        );

        // Tanggal perjalanan
        informasi.addView(
                teks("📅  " + data.tanggal, 12, TEKS, false)
        );

        // Jumlah peserta
        informasi.addView(
                teks("👥  " + data.peserta + " Orang", 12, TEKS, false)
        );

        bagianAtas.addView(gambar);
        bagianAtas.addView(informasi);

        // Status pesanan
        TextView status = buatStatus(data.status);

        LinearLayout barisStatus = new LinearLayout(this);

        barisStatus.setGravity(Gravity.END);
        barisStatus.addView(status);

        kartu.addView(bagianAtas);
        kartu.addView(barisStatus);

        // ======================================
        // GARIS PEMBATAS
        // ======================================

        kartu.addView(garis());

        // ======================================
        // TOTAL PEMBAYARAN DAN TANGGAL PESAN
        // ======================================

        LinearLayout bagianTotal = new LinearLayout(this);

        bagianTotal.setOrientation(
                LinearLayout.HORIZONTAL
        );

        bagianTotal.setGravity(Gravity.CENTER_VERTICAL);

        bagianTotal.setPadding(
                0,
                dp(10),
                0,
                dp(10)
        );

        // Total pembayaran
        LinearLayout total = new LinearLayout(this);

        total.setOrientation(
                LinearLayout.VERTICAL
        );

        total.setLayoutParams(
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1
                )
        );

        total.addView(
                teks("Total Pembayaran", 14, TEKS, true)
        );

        total.addView(
                teks(
                        "Rp " + rupiah.format(data.total),
                        19,
                        HIJAU,
                        true
                )
        );

        // Tanggal pemesanan
        LinearLayout tanggalPesan = new LinearLayout(this);

        tanggalPesan.setOrientation(
                LinearLayout.VERTICAL
        );

        tanggalPesan.setPadding(
                dp(12),
                0,
                0,
                0
        );

        tanggalPesan.setLayoutParams(
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1
                )
        );

        String labelTanggal =
                data.status.equals("Dibatalkan")
                        ? "Tanggal Batal"
                        : "Tanggal Pesan";

        tanggalPesan.addView(
                teks(labelTanggal, 14, ABU, false)
        );

        tanggalPesan.addView(
                teks(
                        "📅  " + data.tanggalPesan,
                        12,
                        TEKS,
                        false
                )
        );

        bagianTotal.addView(total);
        bagianTotal.addView(tanggalPesan);

        kartu.addView(bagianTotal);

        // ======================================
        // INFORMASI STATUS
        // ======================================

        if (data.status.equals("Diproses")) {

            kartu.addView(
                    pesanStatus(
                            "Pembayaran telah kami terima. Pesanan Anda sedang diproses oleh tim kami.",
                            "#FFF4D6",
                            "#795000"
                    )
            );

        } else if (data.status.equals("Dibatalkan")) {

            kartu.addView(
                    pesanStatus(
                            "Pesanan telah dibatalkan atas permintaan Anda.",
                            "#FDEAEA",
                            "#B42318"
                    )
            );
        }

        // ======================================
        // EMPAT TOMBOL AKSI
        // ======================================

        if (data.status.equals("Lunas")
                || data.status.equals("Selesai")) {

            kartu.addView(garis());

            LinearLayout tombolBaris =
                    new LinearLayout(this);

            tombolBaris.setOrientation(
                    LinearLayout.HORIZONTAL
            );

            tombolBaris.setGravity(
                    Gravity.CENTER
            );

            tombolBaris.setWeightSum(4);

            // Tombol Lihat Detail
            tombolBaris.addView(
                    tombolAksi(
                            "📋",
                            "Lihat Detail",
                            data
                    )
            );

            // Tombol E-Ticket
            tombolBaris.addView(
                    tombolAksi(
                            "🎟️",
                            "E-Ticket",
                            data
                    )
            );

            // Tombol Unduh Invoice
            tombolBaris.addView(
                    tombolAksi(
                            "📥",
                            "Unduh Invoice",
                            data
                    )
            );

            // Tombol Hubungi Admin
            tombolBaris.addView(
                    tombolAksi(
                            "🎧",
                            "Hubungi Admin",
                            data
                    )
            );

            kartu.addView(tombolBaris);
        }

        return kartu;
    }

    // ==========================================
    // TOMBOL AKSI DENGAN EMOJI
    // ==========================================

    private View tombolAksi(
            String ikon,
            String nama,
            DataPesanan data
    ) {

        LinearLayout tombol = new LinearLayout(this);

        tombol.setOrientation(
                LinearLayout.VERTICAL
        );

        tombol.setGravity(
                Gravity.CENTER
        );

        tombol.setPadding(
                dp(2),
                dp(6),
                dp(2),
                dp(5)
        );

        GradientDrawable background =
                new GradientDrawable();

        background.setColor(
                Color.parseColor("#FAFAFA")
        );

        background.setCornerRadius(dp(12));

        background.setStroke(
                dp(1),
                Color.parseColor("#E9ECEF")
        );

        tombol.setBackground(background);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        0,
                        dp(65),
                        1
                );

        params.setMargins(
                dp(3),
                dp(5),
                dp(3),
                0
        );

        tombol.setLayoutParams(params);

        // Emoji
        TextView tvIkon = new TextView(this);

        tvIkon.setText(ikon);
        tvIkon.setTextSize(21);
        tvIkon.setGravity(Gravity.CENTER);

        // Nama tombol
        TextView tvNama = new TextView(this);

        tvNama.setText(nama);
        tvNama.setTextColor(HIJAU);
        tvNama.setTextSize(9);
        tvNama.setTypeface(null, Typeface.BOLD);
        tvNama.setGravity(Gravity.CENTER);
        tvNama.setSingleLine(true);

        tombol.addView(tvIkon);
        tombol.addView(tvNama);

        // Aksi tombol
        tombol.setOnClickListener(v -> {

            String pesan;

            switch (nama) {

                case "Lihat Detail":
                    pesan = "Detail pesanan " + data.nama;
                    break;

                case "E-Ticket":
                    pesan = "E-Ticket belum tersedia.";
                    break;

                case "Unduh Invoice":
                    pesan = "Fitur unduh invoice belum dihubungkan.";
                    break;

                case "Hubungi Admin":
                    pesan = "Fitur hubungi admin belum dihubungkan.";
                    break;

                default:
                    pesan = "Menu dipilih.";
                    break;
            }

            Toast.makeText(
                    PesananSayaActivity.this,
                    pesan,
                    Toast.LENGTH_SHORT
            ).show();
        });

        return tombol;
    }

    // ==========================================
    // LABEL STATUS
    // ==========================================

    private TextView buatStatus(String status) {

        TextView label = new TextView(this);

        String teksStatus = status;

        if (status.equals("Lunas")) {
            teksStatus = "✔  Lunas";
        } else if (status.equals("Diproses")) {
            teksStatus = "◷  Diproses";
        } else if (status.equals("Dibatalkan")) {
            teksStatus = "✕  Dibatalkan";
        } else if (status.equals("Selesai")) {
            teksStatus = "✔  Selesai";
        } else if (status.equals("Menunggu Pembayaran")) {
            teksStatus = "◷  Menunggu Pembayaran";
        }

        label.setText(teksStatus);
        label.setTextSize(12);
        label.setTypeface(null, Typeface.BOLD);

        label.setPadding(
                dp(12),
                dp(8),
                dp(12),
                dp(8)
        );

        if (status.equals("Lunas")
                || status.equals("Selesai")) {

            label.setTextColor(
                    Color.rgb(21, 128, 61)
            );

            label.setBackground(
                    buatBackground("#DCFCE7", dp(25))
            );

        } else if (status.equals("Diproses")) {

            label.setTextColor(
                    Color.rgb(133, 77, 14)
            );

            label.setBackground(
                    buatBackground("#FEF3C7", dp(25))
            );

        } else if (status.equals("Dibatalkan")) {

            label.setTextColor(
                    Color.rgb(185, 28, 28)
            );

            label.setBackground(
                    buatBackground("#FEE2E2", dp(25))
            );

        } else {

            label.setTextColor(HIJAU);

            label.setBackground(
                    buatBackground("#DDF3EF", dp(25))
            );
        }

        return label;
    }

    // ==========================================
    // PESAN STATUS
    // ==========================================

    private View pesanStatus(
            String pesan,
            String warna,
            String warnaTeks
    ) {

        TextView info = new TextView(this);

        info.setText("ⓘ  " + pesan);

        info.setTextColor(
                Color.parseColor(warnaTeks)
        );

        info.setTextSize(12);

        info.setPadding(
                dp(12),
                dp(12),
                dp(12),
                dp(12)
        );

        info.setBackground(
                buatBackground(warna, dp(12))
        );

        return info;
    }

    // ==========================================
    // KOMPONEN TEKS
    // ==========================================

    private TextView teks(
            String isi,
            int ukuran,
            int warna,
            boolean tebal
    ) {

        TextView text = new TextView(this);

        text.setText(isi);
        text.setTextSize(ukuran);
        text.setTextColor(warna);

        if (tebal) {
            text.setTypeface(
                    null,
                    Typeface.BOLD
            );
        }

        text.setPadding(
                0,
                dp(4),
                0,
                dp(4)
        );

        return text;
    }

    // ==========================================
    // GARIS PEMBATAS
    // ==========================================

    private View garis() {

        View garis = new View(this);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        dp(1)
                );

        params.setMargins(
                0,
                dp(10),
                0,
                dp(5)
        );

        garis.setLayoutParams(params);

        garis.setBackgroundColor(
                Color.rgb(230, 232, 235)
        );

        return garis;
    }

    // ==========================================
    // BACKGROUND ROUNDED
    // ==========================================

    private GradientDrawable buatBackground(
            int warna,
            int radius
    ) {

        GradientDrawable bg =
                new GradientDrawable();

        bg.setColor(warna);
        bg.setCornerRadius(radius);

        return bg;
    }

    private GradientDrawable buatBackground(
            String warna,
            int radius
    ) {

        return buatBackground(
                Color.parseColor(warna),
                radius
        );
    }

    // ==========================================
    // DP
    // ==========================================

    private int dp(float nilai) {

        return (int) (
                nilai * getResources()
                        .getDisplayMetrics().density
                        + 0.5f
        );
    }

    // ==========================================
    // MODEL DATA PESANAN
    // ==========================================

    private static class DataPesanan {

        String nama;
        String lokasi;
        String tanggal;
        String tanggalPesan;

        int peserta;
        long total;

        String status;

        DataPesanan(
                String nama,
                String lokasi,
                String tanggal,
                String tanggalPesan,
                int peserta,
                long total,
                String status
        ) {

            this.nama = nama;
            this.lokasi = lokasi;
            this.tanggal = tanggal;
            this.tanggalPesan = tanggalPesan;
            this.peserta = peserta;
            this.total = total;
            this.status = status;
        }
    }
}
