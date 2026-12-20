
- Klik **Simpan** menonaktifkan tombol aksi dan mengubah status menjadi `"Saving..."`.
- Query dijalankan di `ExecutorService` (bukan di Event Dispatch Thread).
- Hasil query dikembalikan ke GUI menggunakan `SwingUtilities.invokeLater(...)`.

## Hasil Eksekusi
- **Koneksi & GUI aktif:** Jendela `Tugas 3D - Thread & JDBC` terbuka dan terhubung ke MySQL (`bahan_praktikum`), dengan status bawah menampilkan `Siap`[cite: 2, 6].

![GUI Tugas 3D Terhubung](screenshot/Hasil.png)
