/**
 * Kelas Minuman - Subkelas dari MenuItem yang merepresentasikan item minuman.
 * Mengimplementasikan konsep inheritance dan polymorphism.
 *
 * @author Dede Yudha Nersanto 051-406-571
 * @version 1.0
 */
public class Minuman extends MenuItem {

    // Atribut tambahan khusus minuman (encapsulation)
    private String jenisMinuman;
    private boolean dingin; // true = dingin, false = panas

    /**
     * Konstruktor Minuman
     *
     * @param nama         Nama minuman
     * @param harga        Harga minuman
     * @param jenisMinuman Jenis minuman (misalnya: Jus, Teh, Kopi, dll)
     * @param dingin       true jika disajikan dingin, false jika panas
     */
    public Minuman(String nama, double harga, String jenisMinuman, boolean dingin) {
        super(nama, harga, "Minuman"); // Memanggil konstruktor kelas induk
        this.jenisMinuman = jenisMinuman;
        this.dingin = dingin;
    }

    // =========================================================
    // Getter dan Setter (Encapsulation)
    // =========================================================

    /**
     * Mendapatkan jenis minuman
     * @return jenis minuman
     */
    public String getJenisMinuman() {
        return jenisMinuman;
    }

    /**
     * Mengatur jenis minuman
     * @param jenisMinuman jenis minuman baru
     */
    public void setJenisMinuman(String jenisMinuman) {
        this.jenisMinuman = jenisMinuman;
    }

    /**
     * Mengecek apakah minuman disajikan dingin
     * @return true jika dingin, false jika panas
     */
    public boolean isDingin() {
        return dingin;
    }

    /**
     * Mengatur suhu sajian minuman
     * @param dingin true untuk dingin, false untuk panas
     */
    public void setDingin(boolean dingin) {
        this.dingin = dingin;
    }

    /**
     * Implementasi metode abstrak tampilMenu() (Polymorphism)
     * Menampilkan informasi khusus tentang minuman
     */
    @Override
    public void tampilMenu() {
        System.out.println("-------------------------------------------------");
        System.out.println("MINUMAN: " + getNama());
        System.out.println("  Kategori    : " + getKategori());
        System.out.println("  Jenis       : " + jenisMinuman);
        System.out.println("  Harga       : Rp " + getHarga());
        System.out.println("  Sajian      : " + (dingin ? "Dingin" : "Panas"));
        System.out.println("-------------------------------------------------");
    }

    /**
     * Mengonversi objek Minuman ke format string untuk disimpan ke file
     * Format: MINUMAN|nama|harga|jenisMinuman|dingin
     * @return string representasi Minuman
     */
    @Override
    public String toFileString() {
        return String.format(java.util.Locale.US, "MINUMAN|%s|%.2f|%s|%b",
                getNama(), getHarga(), jenisMinuman, dingin);
    }

    /**
     * Metode statis untuk membuat objek Minuman dari string file
     * @param data array data dari string file
     * @return objek Minuman
     */
    public static Minuman fromFileString(String[] data) {
        // data: [0]=MINUMAN, [1]=nama, [2]=harga, [3]=jenisMinuman, [4]=dingin
        String nama = data[1];
        // Mengganti koma dengan titik agar parseDouble selalu sukses
        double harga = Double.parseDouble(data[2].replace(',', '.'));
        String jenisMinuman = data[3];
        boolean dingin = Boolean.parseBoolean(data[4]);
        return new Minuman(nama, harga, jenisMinuman, dingin);
    }
}
