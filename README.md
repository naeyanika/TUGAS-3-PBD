# SISTEM MANAJEMEN RESTORAN NUSANTARA
### Tugas Praktik 3 - Pemrograman Berbasis Desktop (PBD)

Sistem Informasi Manajemen Restoran Nusantara dibangun menggunakan bahasa pemrograman **Java Console Application**. Program ini mengimplementasikan prinsip-prinsip Pemrograman Berbasis Objek (PBO) secara penuh untuk mengelola daftar menu (makanan, minuman, diskon), mencatat pesanan pelanggan, menghitung biaya transaksi, dan melakukan operasi baca-tulis file (I/O).

---

## IDENTITAS MAHASISWA
* **Nama** : Dede Yudha Nersanto
* **NIM** : 051406571
* **UPBJJ UT** : Jakarta
* **Program Studi** : Sistem Informasi / Teknik Informatika
* **Mata Kuliah** : Pemrograman Berbasis Objek / Desktop

---

## INDIKATOR PENILAIAN & IMPLEMENTASI OOP

1. **Abstraksi (`MenuItem.java`)**
   * Kelas dasar abstrak `MenuItem` mendefinisikan kontrak utama bagi seluruh item di restoran.
   * Memiliki metode abstrak `tampilMenu()` dan `toFileString()` yang wajib diimplementasikan oleh setiap subkelas.

2. **Pewarisan / Inheritance (`Makanan`, `Minuman`, `Diskon`)**
   * Kelas `Makanan`, `Minuman`, dan `Diskon` merupakan kelas turunan langsung (*subclass*) dari kelas `MenuItem`.
   * Menggunakan instruksi `super()` untuk menginisialisasi atribut dasar dari kelas induk.

3. **Enkapsulasi / Encapsulation**
   * Semua atribut di setiap kelas diset sebagai `private`.
   * Akses data dikontrol menggunakan metode Getter dan Setter publik dilengkapi dengan **validasi data** (contoh: persentase diskon harus 0-100%, nominal harga tidak boleh negatif).

4. **Polimorfisme / Polymorphism**
   * Metode `tampilMenu()` diimplementasikan ulang di setiap subkelas untuk menyajikan informasi yang spesifik sesuai jenis item menu.
   * Metode `tampilkanMenu()` pada kelas `Menu` dapat memproses seluruh objek turunan `MenuItem` secara dinamis.

5. **Penanganan Pengecualian / Exception Handling**
   * Menggunakan blok `try-catch` untuk menangani kesalahan konversi data desimal (`NumberFormatException`), indeks menu di luar batas (`IndexOutOfBoundsException`), dan kesalahan I/O saat membaca/menulis file (`IOException`).
   * Pencegahan input tidak valid pada menu interaktif (misalnya input huruf pada pilihan angka).

6. **Operasi I/O & File**
   * Menyimpan dan memuat konfigurasi daftar menu dari file teks **`menu.txt`** secara otomatis dengan penanganan standardisasi pemisah desimal regional (*locale-resilient*).
   * Menyimpan struk belanja pesanan pelanggan sebagai file eksternal `.txt` di dalam direktori **`struk/`** serta menyediakan fitur untuk membaca kembali struk yang tersimpan.

---

## STRUKTUR FOLDER PROYEK
Semua file source code `.java` diletakkan langsung di direktori utama (*root folder*), sementara file kompilasi `.class` disimpan di dalam folder khusus `out/` agar struktur proyek tetap rapi.

```
Tugas 3 - PBD/
├── Makanan.java           <- Subkelas item Makanan
├── Minuman.java           <- Subkelas item Minuman
├── Diskon.java            <- Subkelas item Promo / Diskon
├── MenuItem.java          <- Kelas Abstrak Induk
├── Menu.java              <- Kelas Pengelola Koleksi Menu & I/O
├── Pesanan.java           <- Kelas Pencatat Pesanan & Kalkulator Struk
├── ManajemenRestoran.java <- Pengendali Menu Interaktif & Alur UI Console
├── Main.java              <- Titik Awal Program (Entry Point)
├── menu.txt               <- Database penyimpanan menu makanan
├── out/                   <- Folder berisi file terkompilasi (.class)
├── struk/                 <- Folder penyimpanan struk transaksi (.txt)
├── jalankan.bat           <- Script Windows Shortcut sekali klik
└── README.md              <- Panduan dokumentasi proyek ini
```

---

## CARA MENJALANKAN PROGRAM

### 1. Kompilasi Program (Menggunakan CMD/PowerShell)
Arahkan terminal ke folder `Tugas 3 - PBD` dan jalankan perintah berikut untuk mengompilasi semua source code ke folder `out`:
```bash
javac -encoding UTF-8 *.java -d out
```

### 2. Jalankan Program
Gunakan perintah ini untuk menjalankan aplikasi:
```bash
java -cp out Main
```


---

## DEMO ALUR FITUR UTAMA
1. **Tambah Item**: Menambahkan item makanan, minuman, atau paket diskon baru langsung ke dalam koleksi menu terdaftar.
2. **Tampilkan Menu**: Menampilkan semua daftar hidangan lengkap dengan jenis makanan, penyajian minuman, serta harga akhir setelah dipotong persentase diskon secara rapi.
3. **Pemesanan Baru**: Membuka sesi pesanan berdasarkan nama pelanggan dan nomor meja, memasukkan item menu beserta kuantitas pesanan, menghitung subtotal, diskon otomatis, PPN 11%, dan mencetak struk belanja fisik.
4. **Kelola & Cari Menu**: Mempermudah pencarian nama item menu tertentu atau menghapus menu yang sudah tidak lagi disajikan.
5. **Operasi File**: Melakukan *backup* menu ke file `menu.txt`, memuat data menu, serta membaca arsip berkas struk yang disimpan sebelumnya di folder `struk/`.
