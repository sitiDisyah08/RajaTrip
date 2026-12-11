package com.example.rajatrip;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;

import java.text.NumberFormat;
import java.util.Locale;

public class PembayaranActivity extends Activity {

    private static final long HARGA_PER_ORANG = 3500000L;

    // ==========================================
    // INFORMASI PAKET
    // ==========================================

    private TextView tvNamaPaket;
    private TextView tvLokasi;
    private TextView tvTanggal;
    private TextView tvPeserta;
    private TextView tvJumlahPeserta;
    private TextView tvTotal;

    // ==========================================
    // BANK TRANSFER
    // ==========================================

    private LinearLayout headerBankTransfer;
    private LinearLayout dropdownBank;
    private TextView arrowBankTransfer;

    private LinearLayout bankBCA;
    private LinearLayout bankBNI;
    private LinearLayout bankBRI;
    private LinearLayout bankMandiri;

    private RadioButton rbBankTransfer;
    private RadioButton rbBCA;
    private RadioButton rbBNI;
    private RadioButton rbBRI;
    private RadioButton rbMandiri;

    // ==========================================
    // E-WALLET
    // ==========================================

    private LinearLayout headerEwallet;
    private LinearLayout dropdownEwallet;
    private TextView arrowEwallet;

    private LinearLayout ewalletGoPay;
    private LinearLayout ewalletOVO;
    private LinearLayout ewalletDANA;
    private LinearLayout ewalletShopeePay;

    private RadioButton rbEwallet;
    private RadioButton rbGoPay;
    private RadioButton rbOVO;
    private RadioButton rbDANA;
    private RadioButton rbShopeePay;

    // ==========================================
    // METODE PEMBAYARAN LAINNYA
    // ==========================================

    private RadioButton rbVirtualAccount;
    private RadioButton rbQRIS;

    // ==========================================
    // TOMBOL
    // ==========================================

    private Button btnBayar;
    private TextView btnKembali;

    // ==========================================
    // DATA PEMBAYARAN
    // ==========================================

    private String bankTerpilih = "BCA";
    private String ewalletTerpilih = "GoPay";
    private String metodeTerpilih = "Bank Transfer";

    private boolean bankDropdownTerbuka = true;
    private boolean ewalletDropdownTerbuka = false;

    // ==========================================
    // DATA PESANAN
    // ==========================================

    private String tripTitle;
    private String tripLocation;
    private String tanggal;
    private int jumlahPeserta;

    private final NumberFormat rupiah =
            NumberFormat.getNumberInstance(new Locale("id", "ID"));

    // ==========================================
    // ON CREATE
    // ==========================================

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pembayaran);

        // Informasi paket
        tvNamaPaket = findViewById(R.id.tvNamaPaketPembayaran);
        tvLokasi = findViewById(R.id.tvLokasiPembayaran);
        tvTanggal = findViewById(R.id.tvTanggalPembayaran);
        tvPeserta = findViewById(R.id.tvPesertaPembayaran);
        tvJumlahPeserta = findViewById(R.id.tvJumlahPesertaPembayaran);
        tvTotal = findViewById(R.id.tvTotalPembayaranFinal);

        // Tombol
        btnKembali = findViewById(R.id.btnKembaliPembayaran);
        btnBayar = findViewById(R.id.btnBayarSekarang);

        // Radio metode pembayaran
        rbBankTransfer = findViewById(R.id.rbBankTransfer);
        rbEwallet = findViewById(R.id.rbEwallet);
        rbVirtualAccount = findViewById(R.id.rbVirtualAccount);
        rbQRIS = findViewById(R.id.rbQRIS);

        // Ambil data pesanan
        Intent intent = getIntent();

        tripTitle = intent.getStringExtra("trip_title");
        tripLocation = intent.getStringExtra("trip_location");
        tanggal = intent.getStringExtra("tanggal_pesanan");

        jumlahPeserta = intent.getIntExtra("jumlah_peserta", 5);

        if (jumlahPeserta < 5) {
            jumlahPeserta = 5;
        }

        // Tampilkan informasi paket
        tvNamaPaket.setText(
                tripTitle != null
                        ? tripTitle
                        : "Open Trip Raja Ampat 3D2N"
        );

        tvLokasi.setText(
                tripLocation != null
                        ? tripLocation
                        : "Raja Ampat, Papua Barat"
        );

        tvTanggal.setText(
                tanggal != null
                        ? tanggal
                        : "Belum dipilih"
        );

        tvPeserta.setText(jumlahPeserta + " Orang");
        tvJumlahPeserta.setText(jumlahPeserta + " Orang");

        // Hitung total pembayaran
        long total = HARGA_PER_ORANG * jumlahPeserta;
        tvTotal.setText("Rp " + rupiah.format(total));

        // Inisialisasi dropdown
        inisialisasiBank();
        inisialisasiEwallet();

        // Atur pilihan awal
        aturPilihanAwal();

        // Atur metode pembayaran
        aturMetodePembayaran();

        // Tombol kembali
        btnKembali.setOnClickListener(v -> finish());

        // Tombol bayar
        btnBayar.setOnClickListener(v -> prosesPembayaran());
    }

    // ==========================================
    // INISIALISASI BANK TRANSFER
    // ==========================================

    private void inisialisasiBank() {

        headerBankTransfer = findViewById(R.id.headerBankTransfer);
        dropdownBank = findViewById(R.id.dropdownBank);
        arrowBankTransfer = findViewById(R.id.arrowBankTransfer);

        bankBCA = findViewById(R.id.bankBCA);
        bankBNI = findViewById(R.id.bankBNI);
        bankBRI = findViewById(R.id.bankBRI);
        bankMandiri = findViewById(R.id.bankMandiri);

        rbBCA = findViewById(R.id.rbBCA);
        rbBNI = findViewById(R.id.rbBNI);
        rbBRI = findViewById(R.id.rbBRI);
        rbMandiri = findViewById(R.id.rbMandiri);

        // Klik header Bank Transfer
        headerBankTransfer.setOnClickListener(v -> {

            pilihMetode("Bank Transfer");

            bankDropdownTerbuka = !bankDropdownTerbuka;

            dropdownBank.setVisibility(
                    bankDropdownTerbuka ? View.VISIBLE : View.GONE
            );

            arrowBankTransfer.setText(
                    bankDropdownTerbuka ? "⌃" : "⌄"
            );
        });

        // Klik pilihan bank
        bankBCA.setOnClickListener(v -> pilihBank("BCA"));
        bankBNI.setOnClickListener(v -> pilihBank("BNI"));
        bankBRI.setOnClickListener(v -> pilihBank("BRI"));
        bankMandiri.setOnClickListener(v -> pilihBank("Mandiri"));

        rbBCA.setOnClickListener(v -> pilihBank("BCA"));
        rbBNI.setOnClickListener(v -> pilihBank("BNI"));
        rbBRI.setOnClickListener(v -> pilihBank("BRI"));
        rbMandiri.setOnClickListener(v -> pilihBank("Mandiri"));
    }

    // Memilih bank
    private void pilihBank(String namaBank) {

        bankTerpilih = namaBank;

        pilihMetode("Bank Transfer");

        bankDropdownTerbuka = true;
        dropdownBank.setVisibility(View.VISIBLE);
        arrowBankTransfer.setText("⌃");

        rbBCA.setChecked(namaBank.equals("BCA"));
        rbBNI.setChecked(namaBank.equals("BNI"));
        rbBRI.setChecked(namaBank.equals("BRI"));
        rbMandiri.setChecked(namaBank.equals("Mandiri"));

        aturWarnaPilihan(bankBCA, namaBank.equals("BCA"));
        aturWarnaPilihan(bankBNI, namaBank.equals("BNI"));
        aturWarnaPilihan(bankBRI, namaBank.equals("BRI"));
        aturWarnaPilihan(bankMandiri, namaBank.equals("Mandiri"));
    }

    // ==========================================
    // INISIALISASI E-WALLET
    // ==========================================

    private void inisialisasiEwallet() {

        headerEwallet = findViewById(R.id.headerEwallet);
        dropdownEwallet = findViewById(R.id.dropdownEwallet);
        arrowEwallet = findViewById(R.id.arrowEwallet);

        ewalletGoPay = findViewById(R.id.ewalletGoPay);
        ewalletOVO = findViewById(R.id.ewalletOVO);
        ewalletDANA = findViewById(R.id.ewalletDANA);
        ewalletShopeePay = findViewById(R.id.ewalletShopeePay);

        rbGoPay = findViewById(R.id.rbGoPay);
        rbOVO = findViewById(R.id.rbOVO);
        rbDANA = findViewById(R.id.rbDANA);
        rbShopeePay = findViewById(R.id.rbShopeePay);

        // Klik header E-Wallet
        headerEwallet.setOnClickListener(v -> {

            pilihMetode("E-Wallet");

            ewalletDropdownTerbuka = !ewalletDropdownTerbuka;

            dropdownEwallet.setVisibility(
                    ewalletDropdownTerbuka ? View.VISIBLE : View.GONE
            );

            arrowEwallet.setText(
                    ewalletDropdownTerbuka ? "⌃" : "⌄"
            );
        });

        // Klik pilihan E-Wallet
        ewalletGoPay.setOnClickListener(v -> pilihEwallet("GoPay"));
        ewalletOVO.setOnClickListener(v -> pilihEwallet("OVO"));
        ewalletDANA.setOnClickListener(v -> pilihEwallet("DANA"));
        ewalletShopeePay.setOnClickListener(v -> pilihEwallet("ShopeePay"));

        rbGoPay.setOnClickListener(v -> pilihEwallet("GoPay"));
        rbOVO.setOnClickListener(v -> pilihEwallet("OVO"));
        rbDANA.setOnClickListener(v -> pilihEwallet("DANA"));
        rbShopeePay.setOnClickListener(v -> pilihEwallet("ShopeePay"));
    }

    // Memilih E-Wallet
    private void pilihEwallet(String nama) {

        ewalletTerpilih = nama;

        pilihMetode("E-Wallet");

        ewalletDropdownTerbuka = true;
        dropdownEwallet.setVisibility(View.VISIBLE);
        arrowEwallet.setText("⌃");

        rbGoPay.setChecked(nama.equals("GoPay"));
        rbOVO.setChecked(nama.equals("OVO"));
        rbDANA.setChecked(nama.equals("DANA"));
        rbShopeePay.setChecked(nama.equals("ShopeePay"));

        aturWarnaPilihan(ewalletGoPay, nama.equals("GoPay"));
        aturWarnaPilihan(ewalletOVO, nama.equals("OVO"));
        aturWarnaPilihan(ewalletDANA, nama.equals("DANA"));
        aturWarnaPilihan(ewalletShopeePay, nama.equals("ShopeePay"));
    }

    // ==========================================
    // PILIHAN AWAL
    // ==========================================

    private void aturPilihanAwal() {

        metodeTerpilih = "Bank Transfer";
        bankTerpilih = "BCA";
        ewalletTerpilih = "GoPay";

        // Dropdown Bank terbuka
        bankDropdownTerbuka = true;
        dropdownBank.setVisibility(View.VISIBLE);
        arrowBankTransfer.setText("⌃");

        // Dropdown E-Wallet tertutup
        ewalletDropdownTerbuka = false;
        dropdownEwallet.setVisibility(View.GONE);
        arrowEwallet.setText("⌄");

        // Radio metode
        rbBankTransfer.setChecked(true);
        rbEwallet.setChecked(false);
        rbVirtualAccount.setChecked(false);
        rbQRIS.setChecked(false);

        // Pilihan bank
        rbBCA.setChecked(true);
        rbBNI.setChecked(false);
        rbBRI.setChecked(false);
        rbMandiri.setChecked(false);

        aturWarnaPilihan(bankBCA, true);
        aturWarnaPilihan(bankBNI, false);
        aturWarnaPilihan(bankBRI, false);
        aturWarnaPilihan(bankMandiri, false);

        // Pilihan E-Wallet
        rbGoPay.setChecked(true);
        rbOVO.setChecked(false);
        rbDANA.setChecked(false);
        rbShopeePay.setChecked(false);

        aturWarnaPilihan(ewalletGoPay, true);
        aturWarnaPilihan(ewalletOVO, false);
        aturWarnaPilihan(ewalletDANA, false);
        aturWarnaPilihan(ewalletShopeePay, false);
    }

    // ==========================================
    // METODE PEMBAYARAN
    // ==========================================

    private void aturMetodePembayaran() {

        rbBankTransfer.setOnClickListener(v -> {

            pilihMetode("Bank Transfer");

            bankDropdownTerbuka = true;
            dropdownBank.setVisibility(View.VISIBLE);
            arrowBankTransfer.setText("⌃");
        });

        rbEwallet.setOnClickListener(v -> {

            pilihMetode("E-Wallet");

            ewalletDropdownTerbuka = true;
            dropdownEwallet.setVisibility(View.VISIBLE);
            arrowEwallet.setText("⌃");
        });

        rbVirtualAccount.setOnClickListener(v -> {
            pilihMetode("Virtual Account");
        });

        rbQRIS.setOnClickListener(v -> {
            pilihMetode("QRIS");
        });
    }

    // Mengatur metode yang dipilih
    private void pilihMetode(String metode) {

        metodeTerpilih = metode;

        rbBankTransfer.setChecked(metode.equals("Bank Transfer"));
        rbEwallet.setChecked(metode.equals("E-Wallet"));
        rbVirtualAccount.setChecked(metode.equals("Virtual Account"));
        rbQRIS.setChecked(metode.equals("QRIS"));

        // Tutup dropdown Bank jika bukan Bank Transfer
        if (!metode.equals("Bank Transfer")) {

            bankDropdownTerbuka = false;
            dropdownBank.setVisibility(View.GONE);
            arrowBankTransfer.setText("⌄");
        }

        // Tutup dropdown E-Wallet jika bukan E-Wallet
        if (!metode.equals("E-Wallet")) {

            ewalletDropdownTerbuka = false;
            dropdownEwallet.setVisibility(View.GONE);
            arrowEwallet.setText("⌄");
        }
    }

    // ==========================================
    // WARNA PILIHAN
    // ==========================================

    private void aturWarnaPilihan(View pilihan, boolean terpilih) {

        GradientDrawable background = new GradientDrawable();

        background.setCornerRadius(dp(12));

        if (terpilih) {
            background.setColor(Color.parseColor("#DDF1EF"));
        } else {
            background.setColor(Color.WHITE);
        }

        pilihan.setBackground(background);
    }

    // ==========================================
    // PROSES PEMBAYARAN
    // ==========================================

    private void prosesPembayaran() {

        String penyedia;

        if (metodeTerpilih.equals("Bank Transfer")) {

            penyedia = bankTerpilih;

        } else if (metodeTerpilih.equals("E-Wallet")) {

            penyedia = ewalletTerpilih;

        } else if (metodeTerpilih.equals("Virtual Account")) {

            penyedia = "BCA";

        } else {

            penyedia = "QRIS";
        }

        Intent intent = new Intent(
                PembayaranActivity.this,
                InstruksiPembayaranActivity.class
        );

        intent.putExtra("trip_title", tripTitle);
        intent.putExtra("trip_location", tripLocation);
        intent.putExtra("tanggal_pesanan", tanggal);
        intent.putExtra("jumlah_peserta", jumlahPeserta);
        intent.putExtra("metode_pembayaran", metodeTerpilih);
        intent.putExtra("penyedia_pembayaran", penyedia);

        startActivity(intent);
    }

    // ==========================================
    // KONVERSI DP
    // ==========================================

    private int dp(float nilai) {

        return (int) (nilai * getResources()
                .getDisplayMetrics().density + 0.5f);
    }
}
