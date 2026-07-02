package dashboard;

import barang.Barang;
import config.Koneksi;
import pelanggan.Pelanggan;
import payment.PaymentFactory;
import payment.PaymentStrategy;
import transaksi.Transaksi;

import java.util.List;
import java.util.Scanner;

public class Dashboard {
    private final Koneksi koneksi = Koneksi.getInstance();
    private final Scanner scanner = new Scanner(System.in);

    public void tampilkanMenu() {
        while (true) {
            System.out.println("\n=== MENU POS ===");
            System.out.println("1. Lihat Barang");
            System.out.println("2. Tambah Barang");
            System.out.println("3. Lihat Pelanggan");
            System.out.println("4. Tambah Pelanggan");
            System.out.println("5. Buat Transaksi");
            System.out.println("6. Lihat Riwayat Penjualan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            String pilihan = scanner.nextLine();
            switch (pilihan) {
                case "1" -> tampilkanBarang();
                case "2" -> tambahBarang();
                case "3" -> tampilkanPelanggan();
                case "4" -> tambahPelanggan();
                case "5" -> buatTransaksi();
                case "6" -> tampilkanRiwayat();
                case "0" -> {
                    System.out.println("Terima kasih");
                    return;
                }
                default -> System.out.println("Pilihan tidak valid");
            }
        }
    }

    private void tampilkanBarang() {
        List<Barang> daftar = koneksi.getDaftarBarang();
        System.out.println("\nDaftar Barang:");
        for (Barang barang : daftar) {
            System.out.println(barang);
        }
    }

    private void tambahBarang() {
        System.out.print("Kode barang: ");
        String kode = scanner.nextLine();
        System.out.print("Nama barang: ");
        String nama = scanner.nextLine();
        System.out.print("Harga: ");
        double harga = Double.parseDouble(scanner.nextLine());
        System.out.print("Stok: ");
        int stok = Integer.parseInt(scanner.nextLine());

        Barang barang = new Barang(koneksi.getDaftarBarang().size() + 1, kode, nama, harga, stok);
        koneksi.tambahBarang(barang);
        System.out.println("Barang berhasil ditambah");
    }

    private void tampilkanPelanggan() {
        List<Pelanggan> daftar = koneksi.getDaftarPelanggan();
        System.out.println("\nDaftar Pelanggan:");
        for (Pelanggan pelanggan : daftar) {
            System.out.println(pelanggan);
        }
    }

    private void tambahPelanggan() {
        System.out.print("Nama pelanggan: ");
        String nama = scanner.nextLine();
        System.out.print("Telepon: ");
        String telepon = scanner.nextLine();
        System.out.print("Alamat: ");
        String alamat = scanner.nextLine();

        Pelanggan pelanggan = new Pelanggan(koneksi.getDaftarPelanggan().size() + 1, nama, telepon, alamat);
        koneksi.tambahPelanggan(pelanggan);
        System.out.println("Pelanggan berhasil ditambah");
    }

    private void buatTransaksi() {
        Transaksi transaksi = new Transaksi(koneksi.getDaftarTransaksi().size() + 1, 1, "Cash", 0);
        System.out.print("Masukkan kode barang (tekan enter untuk selesai): ");
        String kode;
        while (!(kode = scanner.nextLine()).isBlank()) {
            Barang barang = koneksi.cariBarangByKode(kode);
            if (barang != null) {
                transaksi.tambahItem(barang);
                System.out.println("Ditambahkan: " + barang.getNama());
            } else {
                System.out.println("Barang tidak ditemukan");
            }
            System.out.print("Masukkan kode barang berikutnya (tekan enter untuk selesai): ");
        }

        System.out.print("Pilih metode pembayaran (cash/qris/transfer): ");
        String metode = scanner.nextLine();
        PaymentStrategy paymentStrategy = PaymentFactory.createPayment(metode);
        transaksi.setMetodePembayaran(paymentStrategy.getName());

        System.out.print("Diskon (%): ");
        double diskon = Double.parseDouble(scanner.nextLine());
        transaksi.setDiskon(diskon);

        double total = paymentStrategy.processPayment(transaksi.hitungTotal());
        System.out.println("\n=== STRUK ===");
        System.out.println("Metode: " + transaksi.getMetodePembayaran());
        System.out.println("Total setelah diskon: Rp" + String.format("%,.0f", total));
        koneksi.tambahTransaksi(transaksi);
    }

    private void tampilkanRiwayat() {
        List<Transaksi> daftar = koneksi.getDaftarTransaksi();
        System.out.println("\nRiwayat Penjualan:");
        if (daftar.isEmpty()) {
            System.out.println("Belum ada transaksi");
            return;
        }
        for (Transaksi transaksi : daftar) {
            System.out.println("Transaksi " + transaksi.getId() + " | Metode: " + transaksi.getMetodePembayaran() + " | Total: Rp" + String.format("%,.0f", transaksi.hitungTotal()));
        }
    }
}
