/**
 * Kelas Main - Entry point utama program Manajemen Restoran.
 *
 * Program ini mengimplementasikan konsep-konsep Pemrograman Berbasis Objek:
 * 1. ABSTRAKSI    - Kelas abstrak MenuItem dengan metode abstrak tampilMenu()
 * 2. INHERITANCE  - Makanan, Minuman, Diskon mewarisi dari MenuItem
 * 3. ENCAPSULATION - Semua atribut private dengan getter/setter
 * 4. POLYMORPHISM  - tampilMenu() memiliki implementasi berbeda di setiap subkelas
 * 5. EXCEPTION    - Exception handling pada input dan operasi file
 * 6. I/O & FILE   - Menyimpan dan memuat menu dari file, menyimpan struk
 * 7. ARRAY/STRING  - ArrayList untuk menyimpan menu dan pesanan
 * 8. KEPUTUSAN    - if-else dan switch untuk logika program
 * 9. PENGULANGAN  - while dan for untuk iterasi menu dan pesanan
 *
 * @author Dede Yudha Nersanto 051-406-571
 * @version 1.0
 */
public class Main {

    /**
     * Titik masuk utama program
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        // Buat dan jalankan sistem manajemen restoran
        ManajemenRestoran restoran = new ManajemenRestoran();
        restoran.jalankan();
    }
}
