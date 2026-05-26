import java.util.Scanner;
import java.io.*;
import java.util.List;

/**
 * Kelas ManajemenRestoran - Kelas utama yang mengelola operasi restoran.
 * Berisi menu utama dan logika interaksi pengguna.
 *
 * @author Dede Yudha Nersanto 051-406-571
 * @version 1.0
 */
public class ManajemenRestoran {

    // Atribut utama (encapsulation)
    private Menu menu;
    private Scanner scanner;
    private static final String FOLDER_STRUK = "struk/";

    /**
     * Konstruktor ManajemenRestoran
     */
    public ManajemenRestoran() {
        this.menu = new Menu();
        this.scanner = new Scanner(System.in);

        // Buat folder struk jika belum ada
        new File(FOLDER_STRUK).mkdirs();
    }

    // =========================================================
    // MENU UTAMA
    // =========================================================

    /**
     * Menjalankan program utama dengan menu interaktif
     */
    public void jalankan() {
        tampilkanHeader();

        // Coba muat menu dari file jika tersedia
        try {
            menu.muatDariFile();
            System.out.println(" Menu berhasil dimuat dari file yang tersimpan sebelumnya.");
        } catch (IOException e) {
            System.out.println("  Memulai dengan menu kosong. (" + e.getMessage() + ")");
            // Tambahkan data contoh jika menu kosong
            inisialisasiMenuContoh();
        }

        boolean lanjut = true;
        while (lanjut) {
            tampilkanMenuUtama();
            int pilihan = bacaIntInput("Pilih menu (1-6): ", 1, 6);

            switch (pilihan) {
                case 1:
                    menuTambahItem();
                    break;
                case 2:
                    menu.tampilkanMenu();
                    break;
                case 3:
                    menuPesanan();
                    break;
                case 4:
                    menuKelolaMenu();
                    break;
                case 5:
                    menuOperasiFile();
                    break;
                case 6:
                    lanjut = konfirmasiKeluar();
                    break;
                default:
                    System.out.println(" Pilihan tidak valid!");
            }
        }

        scanner.close();
        System.out.println("\nTerima kasih! Program ditutup.");
    }

    // =========================================================
    // TAMPILAN
    // =========================================================

    /**
     * Menampilkan header aplikasi
     */
    private void tampilkanHeader() {
        System.out.println("\n============================================================");
        System.out.println("            Sistem Manajemen Restoran Nusantara");
        System.out.println("        Pemrograman Berbasis Desktop - Tugas Praktik 3");
        System.out.println("============================================================\n");
    }

    /**
     * Menampilkan pilihan menu utama
     */
    private void tampilkanMenuUtama() {
        System.out.println("\n=== MENU UTAMA RESTORAN ===");
        System.out.println("  1. Tambah Item Menu");
        System.out.println("  2. Tampilkan Menu");
        System.out.println("  3. Buat Pesanan Baru");
        System.out.println("  4. Kelola Menu");
        System.out.println("  5. Operasi File");
        System.out.println("  6. Keluar");
        System.out.println("===========================");
    }

    // =========================================================
    // FITUR 1: TAMBAH ITEM MENU
    // =========================================================

    /**
     * Sub-menu untuk menambahkan item baru ke dalam menu restoran
     */
    private void menuTambahItem() {
        System.out.println("\n=== TAMBAH ITEM MENU ===");
        System.out.println("  1. Tambah Makanan");
        System.out.println("  2. Tambah Minuman");
        System.out.println("  3. Tambah Diskon");
        System.out.println("  0. Kembali");
        System.out.println("========================");

        int pilihan = bacaIntInput("Pilih jenis item (0-3): ", 0, 3);

        switch (pilihan) {
            case 1:
                tambahMakanan();
                break;
            case 2:
                tambahMinuman();
                break;
            case 3:
                tambahDiskon();
                break;
            case 0:
                return;
        }
    }

    /**
     * Menambahkan item Makanan baru ke menu
     */
    private void tambahMakanan() {
        System.out.println("\n--- TAMBAH MAKANAN BARU ---");

        System.out.print("Nama makanan    : ");
        String nama = scanner.nextLine().trim();

        double harga = bacaDoubleInput("Harga (Rp)      : ", 0);

        System.out.print("Jenis makanan   : ");
        System.out.print("(contoh: Nasi, Mie, Soto, Snack, dll)\n> ");
        String jenis = scanner.nextLine().trim();

        System.out.print("Tersedia? (y/n) : ");
        boolean tersedia = scanner.nextLine().trim().equalsIgnoreCase("y");

        try {
            Makanan makanan = new Makanan(nama, harga, jenis, tersedia);
            menu.tambahItem(makanan);

            System.out.println("\nDetail item yang ditambahkan:");
            makanan.tampilMenu();

        } catch (IllegalArgumentException e) {
            System.out.println("[Error] Gagal menambahkan makanan: " + e.getMessage());
        }
    }

    /**
     * Menambahkan item Minuman baru ke menu
     */
    private void tambahMinuman() {
        System.out.println("\n--- TAMBAH MINUMAN BARU ---");

        System.out.print("Nama minuman    : ");
        String nama = scanner.nextLine().trim();

        double harga = bacaDoubleInput("Harga (Rp)      : ", 0);

        System.out.print("Jenis minuman   : ");
        System.out.print("(contoh: Jus, Teh, Kopi, Sirop, dll)\n> ");
        String jenis = scanner.nextLine().trim();

        System.out.print("Sajian dingin? (y=dingin/n=panas): ");
        boolean dingin = scanner.nextLine().trim().equalsIgnoreCase("y");

        try {
            Minuman minuman = new Minuman(nama, harga, jenis, dingin);
            menu.tambahItem(minuman);

            System.out.println("\nDetail item yang ditambahkan:");
            minuman.tampilMenu();

        } catch (IllegalArgumentException e) {
            System.out.println("[Error] Gagal menambahkan minuman: " + e.getMessage());
        }
    }

    /**
     * Menambahkan item Diskon baru ke menu
     */
    private void tambahDiskon() {
        System.out.println("\n--- TAMBAH DISKON BARU ---");

        System.out.print("Nama item/promo  : ");
        String nama = scanner.nextLine().trim();

        double harga = bacaDoubleInput("Harga asli (Rp)  : ", 0);
        double diskon = bacaDoubleInput("Persentase diskon: ", 0, 100);

        System.out.print("Keterangan diskon: ");
        String keterangan = scanner.nextLine().trim();

        try {
            Diskon itemDiskon = new Diskon(nama, harga, diskon, keterangan);
            menu.tambahItem(itemDiskon);

            System.out.println("\nDetail item yang ditambahkan:");
            itemDiskon.tampilMenu();

        } catch (IllegalArgumentException e) {
            System.out.println("[Error] Gagal menambahkan diskon: " + e.getMessage());
        }
    }

    // =========================================================
    // FITUR 3: PROSES PESANAN
    // =========================================================

    /**
     * Sub-menu untuk membuat dan mengelola pesanan pelanggan
     */
    private void menuPesanan() {
        if (menu.isEmpty()) {
            System.out.println("[Peringatan] Menu masih kosong! Tambahkan item menu terlebih dahulu.");
            return;
        }

        System.out.println("\n--- BUAT PESANAN BARU ---");
        System.out.print("Nama pelanggan : ");
        String namaPelanggan = scanner.nextLine().trim();

        System.out.print("Nomor meja     : ");
        String nomorMeja = scanner.nextLine().trim();

        Pesanan pesanan = new Pesanan(namaPelanggan, nomorMeja);

        boolean selesaiPesan = false;
        while (!selesaiPesan) {
            System.out.println("\n=== MENU PESANAN ===");
            System.out.println("  1. Lihat menu & tambah item");
            System.out.println("  2. Lihat pesanan saat ini");
            System.out.println("  3. Hapus item dari pesanan");
            System.out.println("  4. Selesai & cetak struk");
            System.out.println("  0. Batalkan pesanan");
            System.out.println("====================");

            int pilihan = bacaIntInput("Pilih (0-4): ", 0, 4);

            switch (pilihan) {
                case 1:
                    tambahItemKePesanan(pesanan);
                    break;
                case 2:
                    pesanan.tampilkanPesanan();
                    break;
                case 3:
                    prosesHapusItemDariPesanan(pesanan);
                    break;
                case 4:
                    if (pesanan.isEmpty()) {
                        System.out.println("[Peringatan] Pesanan kosong! Tambahkan item terlebih dahulu.");
                    } else {
                        prosesSelesaiPesanan(pesanan);
                        selesaiPesan = true;
                    }
                    break;
                case 0:
                    System.out.println("Pesanan dibatalkan.");
                    selesaiPesan = true;
                    break;
            }
        }
    }

    /**
     * Menambahkan item dari menu ke pesanan
     * @param pesanan objek pesanan yang sedang aktif
     */
    private void tambahItemKePesanan(Pesanan pesanan) {
        menu.tampilkanMenu();

        System.out.printf("Pilih nomor item (1-%d) atau 0 untuk batal: ", menu.getJumlahItem());
        int nomorItem = bacaIntInput("", 0, menu.getJumlahItem());

        if (nomorItem == 0) return;

        try {
            MenuItem item = menu.getItem(nomorItem);
            int jumlah = bacaIntInput("Jumlah yang dipesan: ", 1, 100);

            pesanan.tambahItem(item, jumlah);

        } catch (IndexOutOfBoundsException e) {
            System.out.println("[Error] " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("[Error] Input tidak valid: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("[Error] " + e.getMessage());
        }
    }

    /**
     * Menghapus item dari pesanan yang sedang berjalan
     * @param pesanan objek pesanan yang sedang aktif
     */
    private void prosesHapusItemDariPesanan(Pesanan pesanan) {
        if (pesanan.isEmpty()) {
            System.out.println("[Peringatan] Pesanan masih kosong.");
            return;
        }

        pesanan.tampilkanPesanan();
        int nomorItem = bacaIntInput("Nomor item yang dihapus (0 = batal): ", 0, pesanan.getJumlahItem());

        if (nomorItem == 0) return;

        try {
            pesanan.hapusItem(nomorItem);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("[Error] " + e.getMessage());
        }
    }

    /**
     * Memproses penyelesaian pesanan: menampilkan dan menyimpan struk
     * @param pesanan objek pesanan yang sudah selesai
     */
    private void prosesSelesaiPesanan(Pesanan pesanan) {
        String struk = pesanan.generateStruk();

        System.out.println("\n" + struk);

        // Tanya apakah ingin menyimpan struk ke file
        System.out.print("Simpan struk ke file? (y/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            simpanStruk(pesanan, struk);
        }
    }

    /**
     * Menyimpan struk pesanan ke file teks
     * @param pesanan objek pesanan
     * @param struk   string struk yang akan disimpan
     */
    private void simpanStruk(Pesanan pesanan, String struk) {
        String namaFile = String.format("%sstruk_pesanan_%04d_%s.txt",
                FOLDER_STRUK,
                pesanan.getNomorPesanan(),
                pesanan.getNamaPelanggan().replaceAll("\\s+", "_"));

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(namaFile))) {
            writer.write(struk);
            System.out.println("Struk berhasil disimpan ke file: " + namaFile);
        } catch (IOException e) {
            System.out.println("[Error] Gagal menyimpan struk: " + e.getMessage());
        }
    }

    // =========================================================
    // FITUR 4: KELOLA MENU
    // =========================================================

    /**
     * Sub-menu untuk mengelola item menu yang sudah ada
     */
    private void menuKelolaMenu() {
        System.out.println("\n=== KELOLA MENU ===");
        System.out.println("  1. Lihat detail item");
        System.out.println("  2. Hapus item dari menu");
        System.out.println("  3. Cari item menu");
        System.out.println("  0. Kembali");
        System.out.println("===================");

        int pilihan = bacaIntInput("Pilih (0-3): ", 0, 3);

        switch (pilihan) {
            case 1:
                lihatDetailItem();
                break;
            case 2:
                hapusItemMenu();
                break;
            case 3:
                cariItemMenu();
                break;
            case 0:
                return;
        }
    }

    /**
     * Menampilkan detail satu item menu menggunakan polymorphism
     */
    private void lihatDetailItem() {
        if (menu.isEmpty()) {
            System.out.println("[Peringatan] Menu masih kosong!");
            return;
        }

        menu.tampilkanMenu();

        try {
            int nomor = bacaIntInput(
                    String.format("Pilih nomor item (1-%d): ", menu.getJumlahItem()),
                    1, menu.getJumlahItem());
            System.out.println("\nDetail item:");
            menu.tampilkanDetailItem(nomor); // Menggunakan polymorphism

        } catch (IndexOutOfBoundsException e) {
            System.out.println("[Error] " + e.getMessage());
        }
    }

    /**
     * Menghapus item dari menu
     */
    private void hapusItemMenu() {
        if (menu.isEmpty()) {
            System.out.println("[Peringatan] Menu masih kosong!");
            return;
        }

        menu.tampilkanMenu();

        try {
            int nomor = bacaIntInput(
                    String.format("Pilih nomor item yang dihapus (1-%d) atau 0 batal: ", menu.getJumlahItem()),
                    0, menu.getJumlahItem());
            if (nomor == 0) return;
            menu.hapusItem(nomor);

        } catch (IndexOutOfBoundsException e) {
            System.out.println("[Error] " + e.getMessage());
        }
    }

    /**
     * Mencari item dalam menu berdasarkan nama
     */
    private void cariItemMenu() {
        System.out.print("Masukkan nama item yang dicari: ");
        String keyword = scanner.nextLine().trim();

        MenuItem hasil = menu.cariItem(keyword);
        if (hasil != null) {
            System.out.println("\nItem ditemukan:");
            hasil.tampilMenu(); // Polymorphism
        } else {
            System.out.println("[Error] Item '" + keyword + "' tidak ditemukan dalam menu.");
        }
    }

    // =========================================================
    // FITUR 5: OPERASI FILE
    // =========================================================

    /**
     * Sub-menu untuk operasi file (simpan/muat menu)
     */
    private void menuOperasiFile() {
        System.out.println("\n=== OPERASI FILE ===");
        System.out.println("  1. Simpan menu ke file");
        System.out.println("  2. Muat menu dari file");
        System.out.println("  3. Lihat daftar struk tersimpan");
        System.out.println("  4. Baca struk dari file");
        System.out.println("  0. Kembali");
        System.out.println("====================");

        int pilihan = bacaIntInput("Pilih (0-4): ", 0, 4);

        switch (pilihan) {
            case 1:
                try {
                    menu.simpanKeFile();
                } catch (IOException e) {
                    System.out.println("[Error] Gagal menyimpan menu: " + e.getMessage());
                }
                break;
            case 2:
                try {
                    menu.muatDariFile();
                } catch (IOException e) {
                    System.out.println("[Error] " + e.getMessage());
                }
                break;
            case 3:
                lihatDaftarStruk();
                break;
            case 4:
                bacaStrukDariFile();
                break;
            case 0:
                return;
        }
    }

    /**
     * Menampilkan daftar file struk yang tersimpan
     */
    private void lihatDaftarStruk() {
        File folderStruk = new File(FOLDER_STRUK);
        File[] fileStruk = folderStruk.listFiles(
                (dir, name) -> name.endsWith(".txt"));

        if (fileStruk == null || fileStruk.length == 0) {
            System.out.println("[Info] Belum ada struk yang tersimpan.");
            return;
        }

        System.out.println("\nDaftar struk tersimpan:");
        System.out.println("-".repeat(50));
        for (int i = 0; i < fileStruk.length; i++) {
            System.out.printf("  [%d] %s%n", (i + 1), fileStruk[i].getName());
        }
        System.out.println("-".repeat(50));
    }

    /**
     * Membaca dan menampilkan isi struk dari file
     */
    private void bacaStrukDariFile() {
        File folderStruk = new File(FOLDER_STRUK);
        File[] fileStruk = folderStruk.listFiles(
                (dir, name) -> name.endsWith(".txt"));

        if (fileStruk == null || fileStruk.length == 0) {
            System.out.println("[Info] Belum ada struk yang tersimpan.");
            return;
        }

        lihatDaftarStruk();
        int pilihan = bacaIntInput(
                String.format("Pilih nomor struk (1-%d) atau 0 batal: ", fileStruk.length),
                0, fileStruk.length);

        if (pilihan == 0) return;

        try (BufferedReader reader = new BufferedReader(
                new FileReader(fileStruk[pilihan - 1]))) {
            System.out.println("\nIsi struk: " + fileStruk[pilihan - 1].getName());
            System.out.println("-".repeat(55));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("[Error] Gagal membaca struk: " + e.getMessage());
        }
    }

    // =========================================================
    // UTILITAS
    // =========================================================

    /**
     * Membaca input integer dari pengguna dengan validasi range
     * @param prompt   Teks yang ditampilkan kepada pengguna
     * @param min      Nilai minimum yang diterima
     * @param max      Nilai maksimum yang diterima
     * @return nilai integer yang valid
     */
    private int bacaIntInput(String prompt, int min, int max) {
        while (true) {
            try {
                System.out.print(prompt);
                int nilai = Integer.parseInt(scanner.nextLine().trim());
                if (nilai >= min && nilai <= max) {
                    return nilai;
                }
                System.out.println("Masukkan angka antara " + min + " dan " + max + "!");
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid! Masukkan angka.");
            }
        }
    }

    /**
     * Membaca input double dari pengguna dengan validasi nilai minimum
     * @param prompt Teks yang ditampilkan kepada pengguna
     * @param min    Nilai minimum yang diterima
     * @return nilai double yang valid
     */
    private double bacaDoubleInput(String prompt, double min) {
        while (true) {
            try {
                System.out.print(prompt);
                double nilai = Double.parseDouble(scanner.nextLine().trim());
                if (nilai >= min) {
                    return nilai;
                }
                System.out.println("Nilai harus >= " + min + "!");
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid! Masukkan angka desimal.");
            }
        }
    }

    /**
     * Membaca input double dengan batas min dan max
     * @param prompt Teks yang ditampilkan kepada pengguna
     * @param min    Nilai minimum
     * @param max    Nilai maksimum
     * @return nilai double yang valid
     */
    private double bacaDoubleInput(String prompt, double min, double max) {
        while (true) {
            try {
                System.out.print(prompt);
                double nilai = Double.parseDouble(scanner.nextLine().trim());
                if (nilai >= min && nilai <= max) {
                    return nilai;
                }
                System.out.println("Nilai harus antara " + min + " dan " + max + "!");
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid! Masukkan angka desimal.");
            }
        }
    }

    /**
     * Menampilkan konfirmasi sebelum keluar dari program
     * @return true jika pengguna ingin keluar, false jika tidak
     */
    private boolean konfirmasiKeluar() {
        System.out.print("\nApakah Anda yakin ingin keluar? (y/n): ");
        String konfirmasi = scanner.nextLine().trim();
        if (konfirmasi.equalsIgnoreCase("y")) {
            // Tawaran untuk menyimpan menu sebelum keluar
            System.out.print("Simpan menu sebelum keluar? (y/n): ");
            if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
                try {
                    menu.simpanKeFile();
                } catch (IOException e) {
                    System.out.println("[Error] Gagal menyimpan menu: " + e.getMessage());
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Menginisialisasi menu dengan data contoh
     * Dipanggil saat tidak ada file menu yang tersedia
     */
    private void inisialisasiMenuContoh() {
        System.out.println("Menambahkan data contoh menu restoran...");

        // Data contoh Makanan
        menu.tambahItem(new Makanan("Nasi Goreng Spesial", 35000, "Nasi", true));
        menu.tambahItem(new Makanan("Mie Ayam Bakso", 28000, "Mie", true));
        menu.tambahItem(new Makanan("Soto Ayam", 25000, "Soto", true));
        menu.tambahItem(new Makanan("Ayam Bakar", 45000, "Lauk", true));
        menu.tambahItem(new Makanan("Gado-Gado", 22000, "Sayuran", true));
        menu.tambahItem(new Makanan("Rendang Daging", 55000, "Lauk", false));

        // Data contoh Minuman
        menu.tambahItem(new Minuman("Es Teh Manis", 8000, "Teh", true));
        menu.tambahItem(new Minuman("Kopi Hitam", 12000, "Kopi", false));
        menu.tambahItem(new Minuman("Jus Alpukat", 18000, "Jus", true));
        menu.tambahItem(new Minuman("Es Jeruk", 10000, "Jus", true));
        menu.tambahItem(new Minuman("Air Mineral", 5000, "Air", false));

        // Data contoh Diskon
        menu.tambahItem(new Diskon("Paket Hemat 1", 50000, 15, "Nasi Goreng + Es Teh - Diskon 15%"));
        menu.tambahItem(new Diskon("Happy Hour Kopi", 12000, 20, "Kopi Hitam Diskon 20% pukul 14-16"));

        System.out.println(menu.getJumlahItem() + " item contoh berhasil ditambahkan!\n");
    }
}
