package transaksi;

import barang.Barang;
import java.util.ArrayList;
import java.util.List;

public class Transaksi {
    private int id;
    private int pelangganId;
    private String metodePembayaran;
    private double diskon;
    private final List<Barang> items = new ArrayList<>();

    public Transaksi() {
    }

    public Transaksi(int id, int pelangganId, String metodePembayaran, double diskon) {
        this.id = id;
        this.pelangganId = pelangganId;
        this.metodePembayaran = metodePembayaran;
        this.diskon = diskon;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getPelangganId() { return pelangganId; }
    public void setPelangganId(int pelangganId) { this.pelangganId = pelangganId; }
    public String getMetodePembayaran() { return metodePembayaran; }
    public void setMetodePembayaran(String metodePembayaran) { this.metodePembayaran = metodePembayaran; }
    public double getDiskon() { return diskon; }
    public void setDiskon(double diskon) { this.diskon = diskon; }
    public List<Barang> getItems() { return items; }
    public void tambahItem(Barang barang) { items.add(barang); }

    public double hitungTotal() {
        double total = 0;
        for (Barang barang : items) {
            total += barang.getHarga();
        }
        return total - (total * diskon / 100);
    }
}
