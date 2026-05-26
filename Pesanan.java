import java.util.ArrayList;
import java.util.List;

/**
 * Kelas Pesanan - Mencatat pesanan pelanggan dan menghitung total biaya.
 * Mengimplementasikan konsep encapsulation dan operasi pada ArrayList.
 *
 * @author Dede Yudha Nersanto 051-406-571
 * @version 1.0
 */
public class Pesanan {

    // Atribut pesanan (encapsulation)
    private String namaPelanggan;
    private String nomorMeja;
    private ArrayList<MenuItem> itemPesanan;        // Item yang dipesan
    private ArrayList<Integer> jumlahPesanan;       // Jumlah per item
    private String waktuPesanan;
    private static int counterPesanan = 0;
    private int nomorPesanan;

    /**
     * Konstruktor Pesanan
     *
     * @param namaPelanggan Nama pelanggan yang memesan
     * @param nomorMeja     Nomor meja pelanggan
     */
    public Pesanan(String namaPelanggan, String nomorMeja) {
        this.namaPelanggan = namaPelanggan;
        this.nomorMeja = nomorMeja;
        this.itemPesanan = new ArrayList<>();
        this.jumlahPesanan = new ArrayList<>();
        this.waktuPesanan = java.time.LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        counterPesanan++;
        this.nomorPesanan = counterPesanan;
    }

    // =========================================================
    // Getter (Encapsulation)
    // =========================================================

    /**
     * Mendapatkan nama pelanggan
     * @return nama pelanggan
     */
    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    /**
     * Mendapatkan nomor meja
     * @return nomor meja
     */
    public String getNomorMeja() {
        return nomorMeja;
    }

    /**
     * Mendapatkan waktu pesanan dibuat
     * @return waktu pesanan
     */
    public String getWaktuPesanan() {
        return waktuPesanan;
    }

    /**
     * Mendapatkan nomor pesanan unik
     * @return nomor pesanan
     */
    public int getNomorPesanan() {
        return nomorPesanan;
    }

    /**
     * Mendapatkan salinan daftar item pesanan
     * @return List berisi item yang dipesan
     */
    public List<MenuItem> getItemPesanan() {
        return new ArrayList<>(itemPesanan);
    }

    /**
     * Mendapatkan jumlah item pesanan
     * @return jumlah total item (baris)
     */
    public int getJumlahItem() {
        return itemPesanan.size();
    }

    // =========================================================
    // Operasi Pesanan
    // =========================================================

    /**
     * Menambahkan item ke pesanan
     * @param item   MenuItem yang dipesan
     * @param jumlah Jumlah item yang dipesan
     * @throws IllegalArgumentException jika item null atau jumlah tidak valid
     */
    public void tambahItem(MenuItem item, int jumlah) {
        if (item == null) {
            throw new IllegalArgumentException("Item pesanan tidak boleh null!");
        }
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah pesanan harus lebih dari 0!");
        }

        // Cek apakah makanan tersedia
        if (item instanceof Makanan && !((Makanan) item).isTersedia()) {
            throw new IllegalStateException(
                    "Makanan '" + item.getNama() + "' sedang tidak tersedia!");
        }

        // Cek apakah item sudah ada dalam pesanan
        int indexExisting = -1;
        for (int i = 0; i < itemPesanan.size(); i++) {
            if (itemPesanan.get(i).getNama().equals(item.getNama())) {
                indexExisting = i;
                break;
            }
        }

        if (indexExisting >= 0) {
            // Update jumlah jika item sudah ada
            jumlahPesanan.set(indexExisting, jumlahPesanan.get(indexExisting) + jumlah);
            System.out.println("Jumlah '" + item.getNama() + "' diperbarui menjadi "
                    + jumlahPesanan.get(indexExisting) + "x");
        } else {
            // Tambah item baru
            itemPesanan.add(item);
            jumlahPesanan.add(jumlah);
            System.out.println("'" + item.getNama() + "' x" + jumlah + " ditambahkan ke pesanan!");
        }
    }

    /**
     * Menghapus item dari pesanan berdasarkan nomor urut di pesanan
     * @param nomorUrut Nomor urut item dalam pesanan (1-based)
     * @throws IndexOutOfBoundsException jika nomor tidak valid
     */
    public void hapusItem(int nomorUrut) {
        if (nomorUrut < 1 || nomorUrut > itemPesanan.size()) {
            throw new IndexOutOfBoundsException(
                    "Nomor item dalam pesanan tidak valid!");
        }
        String namaItem = itemPesanan.get(nomorUrut - 1).getNama();
        itemPesanan.remove(nomorUrut - 1);
        jumlahPesanan.remove(nomorUrut - 1);
        System.out.println("'" + namaItem + "' dihapus dari pesanan.");
    }

    /**
     * Mengecek apakah pesanan kosong
     * @return true jika pesanan kosong
     */
    public boolean isEmpty() {
        return itemPesanan.isEmpty();
    }

    // =========================================================
    // Perhitungan Biaya
    // =========================================================

    /**
     * Menghitung harga efektif satu item (dengan memperhitungkan diskon)
     * @param item   MenuItem
     * @param jumlah Jumlah item
     * @return total harga untuk item tersebut
     */
    private double hitungHargaItem(MenuItem item, int jumlah) {
        if (item instanceof Diskon) {
            // Gunakan harga setelah diskon untuk item Diskon
            return ((Diskon) item).getHargaSetelahDiskon() * jumlah;
        }
        return item.getHarga() * jumlah;
    }

    /**
     * Menghitung total biaya pesanan sebelum pajak
     * @return total biaya
     */
    public double hitungSubtotal() {
        double total = 0;
        for (int i = 0; i < itemPesanan.size(); i++) {
            total += hitungHargaItem(itemPesanan.get(i), jumlahPesanan.get(i));
        }
        return total;
    }

    /**
     * Menghitung pajak (PPN 11%)
     * @return nominal pajak
     */
    public double hitungPajak() {
        return hitungSubtotal() * 0.11; // PPN 11%
    }

    /**
     * Menghitung total biaya termasuk pajak
     * @return total biaya final
     */
    public double hitungTotalAkhir() {
        return hitungSubtotal() + hitungPajak();
    }

    /**
     * Menghitung total nominal diskon yang didapatkan
     * @return total diskon
     */
    public double hitungTotalDiskon() {
        double totalDiskon = 0;
        for (int i = 0; i < itemPesanan.size(); i++) {
            MenuItem item = itemPesanan.get(i);
            if (item instanceof Diskon) {
                totalDiskon += ((Diskon) item).getNominalDiskon() * jumlahPesanan.get(i);
            }
        }
        return totalDiskon;
    }

    // =========================================================
    // Menampilkan & Mencetak Struk
    // =========================================================

    /**
     * Menampilkan ringkasan pesanan saat ini
     */
    public void tampilkanPesanan() {
        if (isEmpty()) {
            System.out.println("[Peringatan] Pesanan masih kosong.");
            return;
        }

        System.out.println("\n=================================================");
        System.out.printf("Pesanan #%04d  -  Meja: %s%n", nomorPesanan, nomorMeja);
        System.out.printf("Pelanggan: %s%n", namaPelanggan);
        System.out.println("-------------------------------------------------");
        System.out.printf("%-3s %-22s %-6s %-12s%n", "No", "Item", "Jml", "Subtotal");
        System.out.println("-------------------------------------------------");

        for (int i = 0; i < itemPesanan.size(); i++) {
            MenuItem item = itemPesanan.get(i);
            int jml = jumlahPesanan.get(i);
            double subtotal = hitungHargaItem(item, jml);
            String namaDisplay = item.getNama().length() > 21
                    ? item.getNama().substring(0, 18) + "..."
                    : item.getNama();

            System.out.printf("%-3d %-22s %-6d Rp%9.2f%n",
                    (i + 1), namaDisplay, jml, subtotal);

            if (item instanceof Diskon) {
                System.out.printf("    (Diskon %.0f%% diterapkan)%n",
                        ((Diskon) item).getPersentaseDiskon());
            }
        }

        System.out.println("-------------------------------------------------");
        System.out.printf("%-35s Rp%9.2f%n", "Subtotal:", hitungSubtotal());
        System.out.printf("%-35s Rp%9.2f%n", "PPN (11%):", hitungPajak());
        System.out.println("-------------------------------------------------");
        System.out.printf("%-35s Rp%9.2f%n", "TOTAL:", hitungTotalAkhir());
        System.out.println("=================================================");
    }

    /**
     * Menghasilkan struk pesanan dalam format string untuk file
     * @return struk pesanan dalam bentuk string
     */
    public String generateStruk() {
        StringBuilder sb = new StringBuilder();
        sb.append("=".repeat(55)).append("\n");
        sb.append("             RESTORAN NUSANTARA\n");
        sb.append("       Jl. Raya Lenteng Agung No.1, Kota Jakarta Selatan\n");
        sb.append("         Telp: 051-406-571\n");
        sb.append("=".repeat(55)).append("\n");
        sb.append(String.format("No. Pesanan  : #%04d%n", nomorPesanan));
        sb.append(String.format("Pelanggan    : %s%n", namaPelanggan));
        sb.append(String.format("No. Meja     : %s%n", nomorMeja));
        sb.append(String.format("Waktu Pesan  : %s%n", waktuPesanan));
        sb.append("-".repeat(55)).append("\n");
        sb.append(String.format("%-3s %-28s %-5s %-12s%n", "No", "Item", "Jml", "Harga"));
        sb.append("-".repeat(55)).append("\n");

        for (int i = 0; i < itemPesanan.size(); i++) {
            MenuItem item = itemPesanan.get(i);
            int jml = jumlahPesanan.get(i);
            double subtotal = hitungHargaItem(item, jml);
            String namaDisplay = item.getNama().length() > 27
                    ? item.getNama().substring(0, 24) + "..."
                    : item.getNama();

            sb.append(String.format("%-3d %-28s %-5d Rp%9.2f%n",
                    (i + 1), namaDisplay, jml, subtotal));

            if (item instanceof Diskon) {
                sb.append(String.format("    >> Diskon %.0f%%: -Rp%.2f%n",
                        ((Diskon) item).getPersentaseDiskon(),
                        ((Diskon) item).getNominalDiskon() * jml));
            }
        }

        sb.append("-".repeat(55)).append("\n");
        sb.append(String.format("%-40s Rp%9.2f%n", "Subtotal:", hitungSubtotal()));
        if (hitungTotalDiskon() > 0) {
            sb.append(String.format("%-40s Rp%9.2f%n", "Total Hemat:", hitungTotalDiskon()));
        }
        sb.append(String.format("%-40s Rp%9.2f%n", "PPN (11%):", hitungPajak()));
        sb.append("=".repeat(55)).append("\n");
        sb.append(String.format("%-40s Rp%9.2f%n", "TOTAL BAYAR:", hitungTotalAkhir()));
        sb.append("=".repeat(55)).append("\n");
        sb.append("     Terima kasih telah makan di tempat kami!\n");
        sb.append("          Selamat menikmati makanan Anda!\n");
        sb.append("=".repeat(55)).append("\n");

        return sb.toString();
    }
}
