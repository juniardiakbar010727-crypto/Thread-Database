# 3D - Java Coding Practice: Thread and Database

Latihan Java Swing + JDBC yang menerapkan DAO (`Connection`, `PreparedStatement`, transaksi `commit`/`rollback`, `ResultSet`), eksekusi database di thread terpisah, pembaruan UI lewat `SwingUtilities.invokeLater`, serta status tombol disable dengan label `"Saving..."`.

## Struktur Folder
- `TesKoneksi.java` — pengujian awal koneksi ke MySQL (`bahan_praktikum`, tabel `pemeriksaan`)
- `PemeriksaanDAO.java` — operasi CRUD dan transaksi menggunakan `PreparedStatement`
- `FormPemeriksaan.java` — antarmuka Swing dengan `ExecutorService` dan `invokeLater`
- `mysql-connector-j-26.10.0.jar` — driver JDBC MySQL (didaftarkan di VS Code *Referenced Libraries*)

## Prasyarat
1. Jalankan MySQL/MariaDB (misalnya lewat XAMPP) dan pastikan database `bahan_praktikum` serta tabel `pemeriksaan` tersedia.
2. Sesuaikan URL, `USER`, dan `PASSWORD` koneksi di `PemeriksaanDAO.java` bila berbeda.
3. Di VS Code, pastikan `mysql-connector-j-26.10.0.jar` masuk ke **JAVA PROJECTS > Referenced Libraries**.

## Kompilasi & Jalankan (Windows)
```bash
javac -cp ".;mysql-connector-j-26.10.0.jar" *.java
java -cp ".;mysql-connector-j-26.10.0.jar" FormPemeriksaan
```

## Catatan Threading & UX
- Klik **Simpan** menonaktifkan tombol aksi dan mengubah status menjadi `"Saving..."`.
- Query dijalankan di `ExecutorService` (bukan di Event Dispatch Thread).
- Hasil query dikembalikan ke GUI menggunakan `SwingUtilities.invokeLater(...)`.

## Hasil Eksekusi
- **Koneksi & GUI aktif:** Jendela `Tugas 3D - Thread & JDBC` terbuka dan terhubung ke MySQL (`bahan_praktikum`), dengan status bawah menampilkan `Siap`[cite: 2, 6].

![GUI Tugas 3D Terhubung](Hasil.png)
