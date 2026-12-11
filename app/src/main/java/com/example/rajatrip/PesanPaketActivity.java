package com.example.rajatrip;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class PesanPaketActivity extends Activity {

    private static final long HARGA_PER_ORANG = 3500000;
    private static final int MIN_PESERTA = 5;

    private int jumlahPeserta = MIN_PESERTA;
    private String tanggalDipilih = "";

    private TextView tvJumlahPeserta;
    private TextView tvRincianJumlah;
    private TextView tvTotalPembayaran;

    private LinearLayout containerTanggal;

    private EditText etNamaPemesan;
    private EditText etEmailPemesan;
    private EditText etWhatsappPemesan;
    private EditText etAsalKota;

    private Button btnLanjut;

    private final TextView[] pilihanTanggal = new TextView[4];

    private final Locale localeIndonesia = new Locale("id", "ID");

    private final NumberFormat formatRupiah =
            NumberFormat.getNumberInstance(localeIndonesia);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pesan_paket);

        // Menghubungkan komponen tampilan
        tvJumlahPeserta = findViewById(R.id.tvJumlahPeserta);
        tvRincianJumlah = findViewById(R.id.tvRincianJumlah);
        tvTotalPembayaran = findViewById(R.id.tvTotalPembayaran);

        containerTanggal = findViewById(R.id.containerTanggal);

        etNamaPemesan = findViewById(R.id.etNamaPemesan);
        etEmailPemesan = findViewById(R.id.etEmailPemesan);
        etWhatsappPemesan = findViewById(R.id.etWhatsappPemesan);
        etAsalKota = findViewById(R.id.etAsalKota);

        TextView btnKembali =
                findViewById(R.id.btnKembaliPesan);

        TextView btnKurang =
                findViewById(R.id.btnKurangPeserta);

        TextView btnTambah =
                findViewById(R.id.btnTambahPeserta);

        btnLanjut =
                findViewById(R.id.btnLanjutPembayaran);

        // Tombol kembali ke halaman sebelumnya
        btnKembali.setOnClickListener(v -> finish());

        // Mengurangi jumlah peserta
        btnKurang.setOnClickListener(v -> {
            if (jumlahPeserta > MIN_PESERTA) {
                jumlahPeserta--;
                updateHarga();
            } else {
                Toast.makeText(
                        PesanPaketActivity.this,
                        "Minimal pemesanan adalah 5 orang",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        // Menambah jumlah peserta
        btnTambah.setOnClickListener(v -> {
            jumlahPeserta++;
            updateHarga();
        });

        // Membuat pilihan tanggal
        buatPilihanTanggal();

        // Memperbarui harga awal
        updateHarga();

        // Tombol lanjut hanya dipasang satu kali
        btnLanjut.setOnClickListener(v -> validasiPesanan());
    }

    // Memperbarui jumlah peserta dan total harga
    private void updateHarga() {

        long total = HARGA_PER_ORANG * jumlahPeserta;

        tvJumlahPeserta.setText(String.valueOf(jumlahPeserta));

        tvRincianJumlah.setText(
                jumlahPeserta + " Orang"
        );

        tvTotalPembayaran.setText(
                "Rp" + formatRupiah.format(total)
        );
    }

    // Membuat pilihan tanggal keberangkatan setiap Jumat
    private void buatPilihanTanggal() {

        containerTanggal.removeAllViews();

        Calendar kalender = Calendar.getInstance();

        int hariSekarang = kalender.get(Calendar.DAY_OF_WEEK);

        int selisih = (Calendar.FRIDAY - hariSekarang + 7) % 7;

        if (selisih == 0) {
            selisih = 7;
        }

        kalender.add(Calendar.DAY_OF_MONTH, selisih);

        SimpleDateFormat formatTanggal =
                new SimpleDateFormat("EEE, dd MMM\nyyyy", localeIndonesia);

        SimpleDateFormat formatTanggalLengkap =
                new SimpleDateFormat("EEEE, dd MMMM yyyy", localeIndonesia);

        for (int i = 0; i < 4; i++) {

            Date tanggal = kalender.getTime();

            String teksTanggal = formatTanggal.format(tanggal);

            String tanggalLengkap =
                    formatTanggalLengkap.format(tanggal);

            TextView item = new TextView(this);

            item.setText(teksTanggal);
            item.setTextSize(13);
            item.setTextColor(Color.parseColor("#101828"));
            item.setGravity(Gravity.CENTER);
            item.setTypeface(null, Typeface.BOLD);
            item.setLineSpacing(5, 1f);

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            dp(108),
                            dp(68)
                    );

            params.setMargins(0, 0, dp(9), 0);

            item.setLayoutParams(params);

            pilihanTanggal[i] = item;

            item.setOnClickListener(v -> {
                tanggalDipilih = tanggalLengkap;
                perbaruiTampilanTanggal();
            });

            containerTanggal.addView(item);

            kalender.add(Calendar.DAY_OF_MONTH, 7);
        }

        // Memilih tanggal pertama secara otomatis
        tanggalDipilih = formatTanggalLengkap.format(getTanggalPertama());

        perbaruiTampilanTanggal();
    }

    // Mengambil tanggal keberangkatan pertama
    private Date getTanggalPertama() {

        Calendar kalender = Calendar.getInstance();

        int hariSekarang = kalender.get(Calendar.DAY_OF_WEEK);

        int selisih = (Calendar.FRIDAY - hariSekarang + 7) % 7;

        if (selisih == 0) {
            selisih = 7;
        }

        kalender.add(Calendar.DAY_OF_MONTH, selisih);

        return kalender.getTime();
    }

    // Mengatur tampilan tanggal yang dipilih
    private void perbaruiTampilanTanggal() {

        SimpleDateFormat formatTanggal =
                new SimpleDateFormat("EEEE, dd MMMM yyyy", localeIndonesia);

        for (int i = 0; i < pilihanTanggal.length; i++) {

            TextView item = pilihanTanggal[i];

            if (item == null) {
                continue;
            }

            Calendar tanggalKalender = Calendar.getInstance();
            tanggalKalender.setTime(getTanggalPertama());
            tanggalKalender.add(Calendar.DAY_OF_MONTH, i * 7);

            String tanggalLengkap =
                    formatTanggal.format(tanggalKalender.getTime());

            boolean terpilih = tanggalLengkap.equals(tanggalDipilih);

            GradientDrawable background = new GradientDrawable();
            background.setCornerRadius(dp(12));

            if (terpilih) {
                background.setColor(Color.parseColor("#DDF1EF"));
                background.setStroke(
                        dp(1),
                        Color.parseColor("#00877F")
                );
            } else {
                background.setColor(Color.WHITE);
                background.setStroke(
                        dp(1),
                        Color.parseColor("#D2D7DC")
                );
            }

            item.setBackground(background);
        }
    }

    // Validasi formulir pemesanan
    private void validasiPesanan() {

        String nama = etNamaPemesan.getText().toString().trim();
        String email = etEmailPemesan.getText().toString().trim();
        String whatsapp = etWhatsappPemesan.getText().toString().trim();
        String kota = etAsalKota.getText().toString().trim();

        if (tanggalDipilih.isEmpty()) {
            Toast.makeText(
                    this,
                    "Silakan pilih tanggal keberangkatan",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        if (nama.isEmpty()) {
            etNamaPemesan.setError("Nama lengkap wajib diisi");
            etNamaPemesan.requestFocus();
            return;
        }

        if (email.isEmpty() ||
                !android.util.Patterns.EMAIL_ADDRESS
                        .matcher(email).matches()) {

            etEmailPemesan.setError("Masukkan email yang valid");
            etEmailPemesan.requestFocus();
            return;
        }

        if (whatsapp.length() < 10) {
            etWhatsappPemesan.setError(
                    "Nomor WhatsApp minimal 10 digit"
            );
            etWhatsappPemesan.requestFocus();
            return;
        }

        if (kota.isEmpty()) {
            etAsalKota.setError("Asal kota wajib diisi");
            etAsalKota.requestFocus();
            return;
        }

        if (jumlahPeserta < MIN_PESERTA) {
            Toast.makeText(
                    this,
                    "Minimal peserta adalah 5 orang",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        // Menghitung total pembayaran
        long total = HARGA_PER_ORANG * jumlahPeserta;

        // Membuka halaman PembayaranActivity
        Intent intent = new Intent(
                PesanPaketActivity.this,
                PembayaranActivity.class
        );

        // Mengirim informasi paket
        intent.putExtra(
                "trip_title",
                "Open Trip Raja Ampat 3D2N"
        );

        intent.putExtra(
                "trip_location",
                "Raja Ampat, Papua Barat"
        );

        // Mengirim tanggal dan jumlah peserta
        intent.putExtra("tanggal_pesanan", tanggalDipilih);
        intent.putExtra("jumlah_peserta", jumlahPeserta);

        // Mengirim data pemesan
        intent.putExtra("nama_pemesan", nama);
        intent.putExtra("email_pemesan", email);
        intent.putExtra("whatsapp_pemesan", whatsapp);
        intent.putExtra("asal_kota", kota);

        // Mengirim total pembayaran
        intent.putExtra("total_pembayaran", total);

        // Menjalankan halaman pembayaran
        startActivity(intent);
    }

    // Mengubah dp menjadi pixel
    private int dp(float nilai) {
        return (int) (nilai * getResources()
                .getDisplayMetrics().density + 0.5f);
    }
}
