CREATE TABLE IF NOT EXISTS barang (
    id INT PRIMARY KEY,
    kode VARCHAR(20),
    nama VARCHAR(100),
    harga DOUBLE,
    stok INT
);

CREATE TABLE IF NOT EXISTS pelanggan (
    id INT PRIMARY KEY,
    nama VARCHAR(100),
    telepon VARCHAR(20),
    alamat VARCHAR(200)
);

CREATE TABLE IF NOT EXISTS transaksi (
    id INT PRIMARY KEY,
    pelanggan_id INT,
    metode_pembayaran VARCHAR(20),
    diskon DOUBLE,
    total DOUBLE
);
