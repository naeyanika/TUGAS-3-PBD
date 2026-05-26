import java.util.ArrayList;
import java.util.List;
import java.io.*;
import java.nio.file.*;

/**
 * Kelas Menu - Mengelola semua item menu dalam restoran.
 * Mengimplementasikan operasi I/O dan operasi file.
 *
 * @author Dede Yudha Nersanto 051-406-571
 * @version 1.0
 */
public class Menu {

    // Atribut ArrayList untuk menyimpan semua item menu (encapsulation)
    private ArrayList<MenuItem> daftarMenu;
    private static final String FILE_MENU = "menu.txt";

    /**
     * Konstruktor Menu - Menginisialisasi daftar menu kosong
     */
    public Menu() {
        this.daftarMenu = new ArrayList<>();
    }

    // =========================================================
    // Getter (Encapsulation)
    // =========================================================

    /**
     * Mendapatkan salinan daftar menu
     * @return List berisi semua item menu
     */
    public List<MenuItem> getDaftarMenu() {
        return new ArrayList<>(daftarMenu); // Defensive copy
    }

    /**
     * Mendapatkan jumlah item dalam menu
     * @return jumlah item menu
     */
    public int getJumlahItem() {
        return daftarMenu.size();
    }

    // =========================================================
    // Operasi CRUD Menu
    // =========================================================

    /**
     * Menambahkan item baru ke menu
     * @param item MenuItem yang akan ditambahkan
     * @throws IllegalArgumentException jika item null
     */
    public void tambahItem(MenuItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item menu tidak boleh null!");
        }
        daftarMenu.add(item);
        System.out.println("Item '" + item.getNama() + "' berhasil ditambahkan ke menu!");
    }

    /**
     * Menghapus item dari menu berdasarkan nomor urut
     * @param nomor Nomor urut item (1-based)
     * @throws IndexOutOfBoundsException jika nomor tidak valid
     */
    public void hapusItem(int nomor) {
        if (nomor < 1 || nomor > daftarMenu.size()) {
            throw new IndexOutOfBoundsException(
                    "Nomor item tidak valid! Pilih antara 1 dan " + daftarMenu.size());
        }
        MenuItem itemDihapus = daftarMenu.remove(nomor - 1);
        System.out.println("Item '" + itemDihapus.getNama() + "' berhasil dihapus dari menu!");
    }

    /**
     * Mengambil item menu berdasarkan nomor urut
     * @param nomor Nomor urut item (1-based)
     * @return MenuItem yang dipilih
     * @throws IndexOutOfBoundsException jika nomor tidak valid
     */
    public MenuItem getItem(int nomor) {
        if (nomor < 1 || nomor > daftarMenu.size()) {
            throw new IndexOutOfBoundsException(
                    "Nomor item tidak valid! Pilih antara 1 dan " + daftarMenu.size());
        }
        return daftarMenu.get(nomor - 1);
    }

    /**
     * Mencari item menu berdasarkan nama
     * @param nama Nama item yang dicari
     * @return MenuItem jika ditemukan, null jika tidak
     */
    public MenuItem cariItem(String nama) {
        for (MenuItem item : daftarMenu) {
            if (item.getNama().equalsIgnoreCase(nama)) {
                return item;
            }
        }
        return null;
    }

    /**
     * Mengecek apakah menu kosong
     * @return true jika menu kosong
     */
    public boolean isEmpty() {
        return daftarMenu.isEmpty();
    }

    // =========================================================
    // Menampilkan Menu (Polymorphism)
    // =========================================================

    /**
     * Menampilkan semua item dalam menu restoran
     * Menggunakan polymorphism melalui pemanggilan tampilMenu()
     */
    public void tampilkanMenu() {
        if (daftarMenu.isEmpty()) {
            System.out.println("[Peringatan] Menu masih kosong. Silakan tambahkan item terlebih dahulu.");
            return;
        }

        System.out.println("\n======================================================");
        System.out.println("              MENU RESTORAN NUSANTARA                 ");
        System.out.println("======================================================");

        // Tampilkan Makanan
        boolean adaMakanan = false;
        for (MenuItem item : daftarMenu) {
            if (item instanceof Makanan) {
                if (!adaMakanan) {
                    System.out.println("\n--- KATEGORI MAKANAN ---");
                    adaMakanan = true;
                }
                int nomor = daftarMenu.indexOf(item) + 1;
                System.out.printf("[%d] %s%n", nomor, item.getNama());
                System.out.printf("    Jenis: %s | Harga: Rp%.0f%n",
                        ((Makanan) item).getJenisMakanan(), item.getHarga());
                System.out.printf("    Status: %s%n",
                        ((Makanan) item).isTersedia() ? "Tersedia" : "Tidak Tersedia");
            }
        }

        // Tampilkan Minuman
        boolean adaMinuman = false;
        for (MenuItem item : daftarMenu) {
            if (item instanceof Minuman) {
                if (!adaMinuman) {
                    System.out.println("\n--- KATEGORI MINUMAN ---");
                    adaMinuman = true;
                }
                int nomor = daftarMenu.indexOf(item) + 1;
                System.out.printf("[%d] %s%n", nomor, item.getNama());
                System.out.printf("    Jenis: %s | Harga: Rp%.0f%n",
                        ((Minuman) item).getJenisMinuman(), item.getHarga());
                System.out.printf("    Sajian: %s%n",
                        ((Minuman) item).isDingin() ? "Dingin" : "Panas");
            }
        }

        // Tampilkan Diskon
        boolean adaDiskon = false;
        for (MenuItem item : daftarMenu) {
            if (item instanceof Diskon) {
                if (!adaDiskon) {
                    System.out.println("\n--- PROMO & DISKON SPESIAL ---");
                    adaDiskon = true;
                }
                int nomor = daftarMenu.indexOf(item) + 1;
                Diskon d = (Diskon) item;
                System.out.printf("[%d] %s%n", nomor, item.getNama());
                System.out.printf("    Harga Asli: Rp%.0f | Diskon: %.0f%%%n",
                        item.getHarga(), d.getPersentaseDiskon());
                System.out.printf("    Harga Akhir: Rp%.0f%n", d.getHargaSetelahDiskon());
                System.out.printf("    Info: %s%n", d.getKeteranganDiskon());
            }
        }

        System.out.println("\n======================================================");
    }

    /**
     * Menampilkan detail satu item menggunakan polymorphism
     * @param nomor Nomor urut item (1-based)
     */
    public void tampilkanDetailItem(int nomor) {
        MenuItem item = getItem(nomor); // Bisa melempar exception
        item.tampilMenu(); // Polymorphism - memanggil implementasi spesifik
    }

    // =========================================================
    // Operasi File (I/O)
    // =========================================================

    /**
     * Menyimpan daftar menu ke file teks
     * @throws IOException jika terjadi kesalahan saat menulis file
     */
    public void simpanKeFile() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_MENU))) {
            writer.write("# File Menu Restoran Nusantara");
            writer.newLine();
            writer.write("# Format: TIPE|nama|harga|atribut1|atribut2");
            writer.newLine();
            writer.write("# Dibuat pada: " + java.time.LocalDateTime.now());
            writer.newLine();

            for (MenuItem item : daftarMenu) {
                writer.write(item.toFileString());
                writer.newLine();
            }
        }
        System.out.println("Menu berhasil disimpan ke file '" + FILE_MENU + "'");
    }

    /**
     * Memuat daftar menu dari file teks
     * @throws IOException            jika file tidak ditemukan atau terjadi kesalahan baca
     * @throws IllegalArgumentException jika format data dalam file tidak valid
     */
    public void muatDariFile() throws IOException {
        File file = new File(FILE_MENU);
        if (!file.exists()) {
            throw new IOException("File menu '" + FILE_MENU + "' tidak ditemukan!");
        }

        daftarMenu.clear(); // Bersihkan menu saat ini
        int berhasil = 0;
        int baris = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_MENU))) {
            String line;
            while ((line = reader.readLine()) != null) {
                baris++;
                line = line.trim();

                // Lewati komentar dan baris kosong
                if (line.startsWith("#") || line.isEmpty()) {
                    continue;
                }

                // Pisahkan data dengan delimiter '|'
                String[] data = line.split("\\|");

                try {
                    switch (data[0].toUpperCase()) {
                        case "MAKANAN":
                            if (data.length < 5) throw new IllegalArgumentException("Data MAKANAN tidak lengkap");
                            daftarMenu.add(Makanan.fromFileString(data));
                            berhasil++;
                            break;
                        case "MINUMAN":
                            if (data.length < 5) throw new IllegalArgumentException("Data MINUMAN tidak lengkap");
                            daftarMenu.add(Minuman.fromFileString(data));
                            berhasil++;
                            break;
                        case "DISKON":
                            if (data.length < 5) throw new IllegalArgumentException("Data DISKON tidak lengkap");
                            daftarMenu.add(Diskon.fromFileString(data));
                            berhasil++;
                            break;
                        default:
                            System.out.println("[Peringatan] Baris " + baris + ": Tipe tidak dikenal '" + data[0] + "', dilewati.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("[Peringatan] Baris " + baris + ": Format angka tidak valid, dilewati. (" + e.getMessage() + ")");
                } catch (IllegalArgumentException e) {
                    System.out.println("[Peringatan] Baris " + baris + ": " + e.getMessage() + ", dilewati.");
                }
            }
        }
        System.out.println("Menu berhasil dimuat dari file! " + berhasil + " item dimuat.");
    }
}
