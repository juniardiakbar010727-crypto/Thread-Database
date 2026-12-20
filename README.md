<<<<<<< HEAD
# 3D - Java Coding Practice: Thread and Database

Latihan Java Swing + JDBC yang menerapkan DAO (`Connection`, `PreparedStatement`, transaksi `commit`/`rollback`, `ResultSet`), eksekusi database di thread terpisah, pembaruan UI lewat `SwingUtilities.invokeLater`, serta status tombol disable dengan label `"Saving..."`.

## Struktur Folder
- `TesKoneksi.java` — pengujian awal koneksi ke MySQL (`bahan_praktikum`, tabel `pemeriksaan`)
- `PemeriksaanDAO.java` — operasi CRUD dan transaksi menggunakan `PreparedStatement`
- `FormPemeriksaan.java` — antarmuka Swing dengan `ExecutorService` dan `invokeLater`
- `mysql-connector-j-26.10.0.jar` — driver JDBC MySQL (didaftarkan di VS Code *Referenced Libraries*)
git
## Prasyarat
1. Jalankan MySQL/MariaDB (misalnya lewat XAMPP) dan pastikan database `bahan_praktikum` serta tabel `pemeriksaan` tersedia.
2. Sesuaikan URL, `USER`, dan `PASSWORD` koneksi di `PemeriksaanDAO.java` bila berbeda.
3. Di VS Code, pastikan `mysql-connector-j-26.10.0.jar` masuk ke **JAVA PROJECTS > Referenced Libraries**.

## Kompilasi & Jalankan (Windows)
=======
## Identitas Pengumpulan
- **NIM:** F1D02510062
- **Nama:** Juniardi Akbar

# 3D - Java Coding Practice: Thread and Database

Latihan dan *case study* Java Swing + JDBC untuk materi **Thread dan Database**, disusun dengan pendekatan DAO (`Connection`, `PreparedStatement`, transaksi `commit`/`rollback`, `ResultSet`), eksekusi database di thread terpisah, pembaruan UI lewat `SwingUtilities.invokeLater`, serta status tombol *disable* dengan label `"Saving..."`.

## Ketentuan yang Diterapkan
- **Database & VS Code:** Menggunakan `mysql-connector-j-26.10.0.jar` di folder proyek dan didaftarkan pada **JAVA PROJECTS > Referenced Libraries**.
- **DAO CRUD & Transaksi:** `PemeriksaanDAO.java` memakai `Connection`, `PreparedStatement`, `setAutoCommit(false)`, `commit()`/`rollback()`, dan `ResultSet`.
- **Pola Threading:** `FormPemeriksaan.java` menjalankan operasi database lewat `ExecutorService` lalu memperbarui GUI melalui `SwingUtilities.invokeLater(...)`.
- **UX Tombol:** Saat tombol aksi diklik, tombol dinonaktifkan sementara dan status menampilkan `"Saving..."` hingga selesai.

## Struktur Proyek
- `TesKoneksi.java` — pengujian awal koneksi ke MySQL (`bahan_praktikum`, tabel `pemeriksaan`)
- `PemeriksaanDAO.java` — operasi CRUD dan transaksi menggunakan `PreparedStatement`
- `FormPemeriksaan.java` — antarmuka Swing dengan thread DB dan `invokeLater`
- `mysql-connector-j-26.10.0.jar` — driver JDBC MySQL
- `screenshots/` — dokumentasi hasil eksekusi aplikasi

## Cara Menjalankan (Windows)
1. Nyalakan MySQL/MariaDB (misalnya lewat XAMPP) dan pastikan database `bahan_praktikum` serta tabel `pemeriksaan` tersedia.
2. Sesuaikan `URL`, `USER`, dan `PASSWORD` di `PemeriksaanDAO.java` jika berbeda.
3. Kompilasi dan jalankan dari terminal di folder `mysql_JDBC`:

>>>>>>> 3356d05 (RECREATE README.md)
```bash
javac -cp ".;mysql-connector-j-26.10.0.jar" *.java
java -cp ".;mysql-connector-j-26.10.0.jar" FormPemeriksaan
```

<<<<<<< HEAD
## Catatan Threading & UX
- Klik **Simpan** menonaktifkan tombol aksi dan mengubah status menjadi `"Saving..."`.
- Query dijalankan di `ExecutorService` (bukan di Event Dispatch Thread).
- Hasil query dikembalikan ke GUI menggunakan `SwingUtilities.invokeLater(...)`.

## Hasil Eksekusi
- **Koneksi & GUI aktif:** Jendela `Tugas 3D - Thread & JDBC` terbuka dan terhubung ke MySQL (`bahan_praktikum`), dengan status bawah menampilkan `Siap`[cite: 2, 6].

![GUI Tugas 3D Terhubung](Hasil.png)
=======
## Hasil Eksekusi
- **Koneksi & GUI aktif:** Jendela `Tugas 3D - Thread & JDBC` berhasil terbuka dan terhubung ke database `bahan_praktikum`, dengan status bawah menampilkan `Siap`.

![GUI Tugas 3D Terhubung](screenshots/hasil-gui.png)
>>>>>>> 3356d05 (RECREATE README.md)
