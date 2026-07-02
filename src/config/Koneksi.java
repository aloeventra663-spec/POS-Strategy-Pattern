package config;

import barang.Barang;
import pelanggan.Pelanggan;
import transaksi.Transaksi;

import java.util.ArrayList;
import java.util.List;

private static final String URL = "jdbc:mysql://localhost:3306/pos_strategy";
private static final String USER = "admin";
private static final String PASSWORD = "123";

public class Koneksi {
    private static Koneksi instance;
    private final List<Barang> daftarBarang = new ArrayList<>();
    private final List<Pelanggan> daftarPelanggan = new ArrayList<>();
    private final List<Transaksi> daftarTransaksi = new ArrayList<>();

    private Koneksi() {
        seedData();
    }

    public static Koneksi getInstance() {
        if (instance == null) {
            instance = new Koneksi();
        }
        return instance;
    }

    private void seedData() {
        daftarBarang.add(new Barang(1, "BRG001", "Kopi Arabica", 18000, 10));
        daftarBarang.add(new Barang(2, "BRG002", "Mie Instan", 3500, 20));
        daftarBarang.add(new Barang(3, "BRG003", "Air Mineral", 4000, 30));
        daftarPelanggan.add(new Pelanggan(1, "Andi", "081234567890", "Bandung"));
        daftarPelanggan.add(new Pelanggan(2, "Budi", "081234567891", "Jakarta"));
    }

    public List<Barang> getDaftarBarang() { return daftarBarang; }
    public List<Pelanggan> getDaftarPelanggan() { return daftarPelanggan; }
    public List<Transaksi> getDaftarTransaksi() { return daftarTransaksi; }
    public void tambahBarang(Barang barang) { daftarBarang.add(barang); }
    public void tambahPelanggan(Pelanggan pelanggan) { daftarPelanggan.add(pelanggan); }
    public void tambahTransaksi(Transaksi transaksi) { daftarTransaksi.add(transaksi); }
    public Barang cariBarangByKode(String kode) {
        for (Barang barang : daftarBarang) {
            if (barang.getKode().equalsIgnoreCase(kode)) {
                return barang;
            }
        }
        return null;
    }
}
