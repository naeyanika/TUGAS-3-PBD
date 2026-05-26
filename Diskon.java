/**
 * Kelas Diskon - Subkelas dari MenuItem yang merepresentasikan item dengan diskon khusus.
 * Mengimplementasikan konsep inheritance dan polymorphism.
 *
 * @author Dede Yudha Nersanto 051-406-571
 * @version 1.0
 */
public class Diskon extends MenuItem {

    // Atribut tambahan khusus diskon (encapsulation)
    private double persentaseDiskon; // dalam persen (0-100)
    private String keteranganDiskon;

    /**
     * Konstruktor Diskon
     *
     * @param nama               Nama item menu yang mendapat diskon
     * @param hargaAsli          Harga asli sebelum diskon
     * @param persentaseDiskon   Persentase diskon (0-100)
     * @param keteranganDiskon   Keterangan tentang diskon
     */
    public Diskon(String nama, double hargaAsli, double persentaseDiskon, String keteranganDiskon) {
        super(nama, hargaAsli, "Diskon"); // Memanggil konstruktor kelas induk
        setPersentaseDiskon(persentaseDiskon); // Validasi melalui setter
        this.keteranganDiskon = keteranganDiskon;
    }

    // =========================================================
    // Getter dan Setter (Encapsulation)
    // =========================================================

    /**
     * Mendapatkan persentase diskon
     * @return persentase diskon
     */
    public double getPersentaseDiskon() {
        return persentaseDiskon;
    }

    /**
     * Mengatur persentase diskon dengan validasi
     * @param persentaseDiskon nilai diskon (0-100)
     * @throws IllegalArgumentException jika diskon tidak valid
     */
    public void setPersentaseDiskon(double persentaseDiskon) {
        if (persentaseDiskon < 0 || persentaseDiskon > 100) {
            throw new IllegalArgumentException(
                    "Persentase diskon harus antara 0 dan 100! Nilai: " + persentaseDiskon);
        }
        this.persentaseDiskon = persentaseDiskon;
    }

    /**
     * Mendapatkan keterangan diskon
     * @return keterangan diskon
     */
    public String getKeteranganDiskon() {
        return keteranganDiskon;
    }

    /**
     * Mengatur keterangan diskon
     * @param keteranganDiskon keterangan diskon baru
     */
    public void setKeteranganDiskon(String keteranganDiskon) {
        this.keteranganDiskon = keteranganDiskon;
    }

    /**
     * Menghitung harga setelah diskon diterapkan
     * @return harga setelah diskon
     */
    public double getHargaSetelahDiskon() {
        return getHarga() * (1 - persentaseDiskon / 100.0);
    }

    /**
     * Menghitung jumlah nominal diskon
     * @return nominal potongan diskon
     */
    public double getNominalDiskon() {
        return getHarga() * (persentaseDiskon / 100.0);
    }

    /**
     * Implementasi metode abstrak tampilMenu() (Polymorphism)
     * Menampilkan informasi khusus tentang diskon
     */
    @Override
    public void tampilMenu() {
        System.out.println("-------------------------------------------------");
        System.out.println("DISKON: " + getNama());
        System.out.println("  Kategori    : " + getKategori());
        System.out.println("  Keterangan  : " + keteranganDiskon);
        System.out.println("  Harga Asli  : Rp " + getHarga());
        System.out.println("  Diskon      : " + persentaseDiskon + "%");
        System.out.println("  Hemat       : Rp " + getNominalDiskon());
        System.out.println("  Harga Akhir : Rp " + getHargaSetelahDiskon());
        System.out.println("-------------------------------------------------");
    }

    /**
     * Mengonversi objek Diskon ke format string untuk disimpan ke file
     * Format: DISKON|nama|harga|persentaseDiskon|keteranganDiskon
     * @return string representasi Diskon
     */
    @Override
    public String toFileString() {
        return String.format(java.util.Locale.US, "DISKON|%s|%.2f|%.2f|%s",
                getNama(), getHarga(), persentaseDiskon, keteranganDiskon);
    }

    /**
     * Metode statis untuk membuat objek Diskon dari string file
     * @param data array data dari string file
     * @return objek Diskon
     */
    public static Diskon fromFileString(String[] data) {
        // data: [0]=DISKON, [1]=nama, [2]=harga, [3]=persentaseDiskon, [4]=keteranganDiskon
        String nama = data[1];
        // Mengganti koma dengan titik agar parseDouble selalu sukses
        double harga = Double.parseDouble(data[2].replace(',', '.'));
        double persentase = Double.parseDouble(data[3].replace(',', '.'));
        String keterangan = data[4];
        return new Diskon(nama, harga, persentase, keterangan);
    }
}
