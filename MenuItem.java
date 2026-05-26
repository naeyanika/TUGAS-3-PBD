/**
 * Kelas abstrak MenuItem - Kelas dasar untuk semua item menu restoran.
 * Mengimplementasikan konsep abstraksi dan encapsulation.
 *
 * @author Dede Yudha Nersanto 051-406-571
 * @version 1.0
 */
public abstract class MenuItem {

    // Atribut dengan encapsulation (private)
    private String nama;
    private double harga;
    private String kategori;

    /**
     * Konstruktor MenuItem
     *
     * @param nama     Nama item menu
     * @param harga    Harga item menu
     * @param kategori Kategori item menu
     */
    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // =========================================================
    // Getter dan Setter (Encapsulation)
    // =========================================================

    /**
     * Mendapatkan nama item menu
     * @return nama item menu
     */
    public String getNama() {
        return nama;
    }

    /**
     * Mengatur nama item menu
     * @param nama nama baru item menu
     */
    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama item menu tidak boleh kosong!");
        }
        this.nama = nama;
    }

    /**
     * Mendapatkan harga item menu
     * @return harga item menu
     */
    public double getHarga() {
        return harga;
    }

    /**
     * Mengatur harga item menu
     * @param harga harga baru item menu
     */
    public void setHarga(double harga) {
        if (harga < 0) {
            throw new IllegalArgumentException("Harga tidak boleh negatif!");
        }
        this.harga = harga;
    }

    /**
     * Mendapatkan kategori item menu
     * @return kategori item menu
     */
    public String getKategori() {
        return kategori;
    }

    /**
     * Mengatur kategori item menu
     * @param kategori kategori baru item menu
     */
    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    /**
     * Metode abstrak yang harus diimplementasikan oleh setiap subkelas.
     * Menampilkan informasi spesifik tentang item menu (Polymorphism).
     */
    public abstract void tampilMenu();

    /**
     * Metode abstrak untuk mengonversi item menu ke format string (untuk file I/O)
     * @return representasi string dari item menu
     */
    public abstract String toFileString();

    /**
     * Representasi string umum dari MenuItem
     * @return string representasi item menu
     */
    @Override
    public String toString() {
        return String.format("%-25s | Rp %10.2f | %s", nama, harga, kategori);
    }
}
