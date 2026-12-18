# p14-transaksi-laporan

**Mata Kuliah:** Pemrograman Berbasis Objek 2 (TIF1508), Pertemuan 14
**Nama:** [isi nama]
**NPM:** [isi NPM]

Proyek SiPerpus dengan fitur transaksi peminjaman dan pengembalian, halaman laporan (daftar peminjaman dengan penyaring dan rekap per buku), ekspor CSV, dan cetak.

---

## Jawaban Eksperimen Praktikum 6

**1. Mengganti `IS NULL` menjadi `= NULL` di `LaporanDaoJdbc.peminjamanAktif`**

Tabel "Buku yang belum dikembalikan" di halaman Peminjaman menjadi kosong. Di SQL, perbandingan apa pun dengan NULL memakai `=` tidak pernah bernilai benar, sehingga tidak ada baris yang lolos. Pemeriksaan NULL harus memakai `IS NULL` atau `IS NOT NULL`. Kode sudah dikembalikan ke `IS NULL`.

**2. Meminjam buku kepada anggota yang sama sampai empat kali**

Pada percobaan keempat muncul pesan penolakan: "[salin pesan persis yang tampil di aplikasi]". Pesan ini dihasilkan oleh `PeminjamanService` yang melempar `AturanPeminjamanException` karena melewati batas pinjam aktif. `PeminjamanController` menangkap exception itu dan menampilkannya lewat `view.tampilkanPeringatan`. Aturan batas pinjam berada di service, bukan di view.

**3. Mengembalikan buku setelah jatuh tempo, lalu membuka tab Buku**

Stok langsung berubah tanpa menekan tombol apa pun karena `JendelaUtama` mendengarkan event `stateChanged` pada `halamanTab`. Setiap tab dibuka, `aksiSaatDibuka` memanggil `BukuController.segarkan()` yang memuat ulang data dari database. Stok sendiri sudah diperbarui oleh `PeminjamanService.kembalikan` saat pengembalian dicatat. Tab Buku hanya menampilkan data terbaru.

---

## Jawaban Eksperimen Tugas 2

**1. Status Terlambat pada 01/09/2026 sampai 30/09/2026**

Pada 18/12/2026, hasilnya 4 transaksi (id 3, 4, 6, 8) dengan total denda Rp0.

![Laporan status Terlambat](screenshots/laporan-terlambat.png)

Hasil dapat berbeda pada hari lain karena status Terlambat tidak disimpan di database. Status dihitung setiap laporan dibuka dengan kondisi `tanggal_kembali IS NULL AND jatuh_tempo < ?`, dengan parameter `LocalDate.now()` (hari ini). Contohnya pada 10/09/2026 belum ada yang terlambat, dan pada 20/09/2026 baru id 3 dan 4 yang terlambat. Makin lama waktu berlalu, makin banyak peminjaman yang belum kembali berstatus Terlambat. Denda Rp0 karena denda baru dihitung dan disimpan saat buku dikembalikan.

**2. Ekspor CSV dan rumus SUM di Excel**

Kolom Denda dapat dijumlahkan dengan `SUM`. Hasil `SUM` pada [rentang yang diekspor] adalah [isi angka, misalnya 6000]. Alasannya:

- `EksporCsv` menulis nilai denda sebagai angka mentah (`3000`), bukan teks `Rp3.000`, karena TableModel menyimpan denda bertipe `Long`. Format rupiah hanya dibuat saat tampil oleh `RupiahRenderer`.
- Pemisah titik koma (`;`) membuat kolom terpisah dengan benar di Excel berlokal Indonesia.
- Penanda BOM UTF-8 membuat huruf terbaca benar.

![CSV di Excel](screenshots/csv-excel.png)

**3. Cetak dengan Microsoft Print to PDF**

- Judul pada PDF: "[salin judul yang tampil, misalnya SiPerpus, Daftar Peminjaman 01/09/2026 sampai 30/09/2026]"
- Nomor halaman: "[salin format nomor halaman yang tampil]"

Judul dibentuk di `LaporanController.cetak()` lalu diteruskan ke `JTable.print` sebagai header, sedangkan nomor halaman ditambahkan otomatis oleh `JTable.print` di footer.

---

## Test Results

Semua test lulus (39 test).

![Test Results](screenshots/test-results.png)

---

## Deklarasi Penggunaan AI

Saya menggunakan Claude (Anthropic) untuk:

- menjelaskan isi modul dan ringkasan langkah pengerjaan tugas,
- menelusuri error koneksi MySQL ("Communications link failure") dan cara mereset database dengan phpMyAdmin,
- menyusun draf jawaban eksperimen dan kerangka README ini.

Seluruh kode saya jalankan sendiri, dan jawaban eksperimen saya cocokkan dengan hasil yang tampil di aplikasi saya.
