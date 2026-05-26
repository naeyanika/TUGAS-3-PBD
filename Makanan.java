/**
 * Kelas Makanan - Subkelas dari MenuItem yang merepresentasikan item makanan.
 * Mengimplementasikan konsep inheritance dan polymorphism.
 *
 * @author Dede Yudha Nersanto 051-406-571
 * @version 1.0
 */
public class Makanan extends MenuItem {

    // Atribut tambahan khusus makanan (encapsulation)
    private String jenisMakanan;
    private boolean tersedia;

    /**
     * Konstruktor Makanan
     *
     * @param nama         Nama makanan
     * @param harga        Harga makanan
     * @param jenisMakanan Jenis makanan (misalnya: Nasi, Mie, Snack, dll)
     * @param tersedia     Status ketersediaan makanan
     */
    public Makanan(String nama, double harga, String jenisMakanan, boolean tersedia) {
        super(nama, harga, "Makanan"); // Memanggil konstruktor kelas induk
        this.jenisMakanan = jenisMakanan;
        this.tersedia = tersedia;
    }

    // =========================================================
    // Getter dan Setter (Encapsulation)
    // =========================================================

    /**
     * Mendapatkan jenis makanan
     * @return jenis makanan
     */
    public String getJenisMakanan() {
        return jenisMakanan;
    }

    /**
     * Mengatur jenis makanan
     * @param jenisMakanan jenis makanan baru
     */
    public void setJenisMakanan(String jenisMakanan) {
        this.jenisMakanan = jenisMakanan;
    }

    /**
     * Mengecek apakah makanan tersedia
     * @return true jika tersedia, false jika tidak
     */
    public boolean isTersedia() {
        return tersedia;
    }

    /**
     * Mengatur status ketersediaan makanan
     * @param tersedia status ketersediaan
     */
    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    /**
     * Implementasi metode abstrak tampilMenu() (Polymorphism)
     * Menampilkan informasi khusus tentang makanan
     */
    @Override
    public void tampilMenu() {
        System.out.println("-------------------------------------------------");
        System.out.println("MAKANAN: " + getNama());
        System.out.println("  Kategori    : " + getKategori());
        System.out.println("  Jenis       : " + jenisMakanan);
        System.out.println("  Harga       : Rp " + getHarga());
        System.out.println("  Status      : " + (tersedia ? "Tersedia" : "Tidak Tersedia"));
        System.out.println("-------------------------------------------------");
    }

    /**
     * Mengonversi objek Makanan ke format string untuk disimpan ke file
     * Format: MAKANAN|nama|harga|jenisMakanan|tersedia
     * @return string representasi Makanan
     */
    @Override
    public String toFileString() {
        return String.format(java.util.Locale.US, "MAKANAN|%s|%.2f|%s|%b",
                getNama(), getHarga(), jenisMakanan, tersedia);
    }

    /**
     * Metode statis untuk membuat objek Makanan dari string file
     * @param data array data dari string file
     * @return objek Makanan
     */
    public static Makanan fromFileString(String[] data) {
        // data: [0]=MAKANAN, [1]=nama, [2]=harga, [3]=jenisMakanan, [4]=tersedia
        String nama = data[1];
        // Mengganti koma dengan titik agar parseDouble selalu sukses
        double harga = Double.parseDouble(data[2].replace(',', '.'));
        String jenisMakanan = data[3];
        boolean tersedia = Boolean.parseBoolean(data[4]);
        return new Makanan(nama, harga, jenisMakanan, tersedia);
    }
}
