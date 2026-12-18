# p14-transaksi-laporan

**Mata Kuliah:** Pemrograman Berbasis Objek 2 (TIF1508), Pertemuan 14

**Nama:** Nadiya Ramadani

**NPM:** 24100010237

Proyek SiPerpus dengan fitur transaksi peminjaman dan pengembalian, halaman laporan (daftar peminjaman dengan penyaring dan rekap per buku), ekspor CSV, dan cetak.

---

## Jawaban Eksperimen Praktikum 6


**1. Mengganti `IS NULL` menjadi `= NULL` di `LaporanDaoJdbc.peminjamanAktif`**

Tabel "Buku yang belum dikembalikan" di halaman Peminjaman menjadi kosong. Di SQL,
perbandingan dengan NULL memakai `=` tidak pernah bernilai benar, sehingga tidak ada baris yang lolos. Pemeriksaan NULL harus memakai `IS NULL` atau `IS NOT NULL`.
Kode sudah dikembalikan ke `IS NULL`.

**2. Meminjam buku kepada anggota yang sama sampai empat kali**

Saat Siti Rahmah meminjam buku BD-001 (Sistem Basis Data) berulang kali, pada percobaan keempat muncul dialog Peringatan dengan pesan: "Stok buku "Sistem Basis Data" sedang habis." Penyebabnya, stok BD-001 sudah 0 setelah dipinjam tiga kali sebelumnya.
Pesan ini dihasilkan oleh kelas `PeminjamanService`, yang memeriksa aturan peminjamanlalu melempar `AturanPeminjamanException`. `PeminjamanController` menangkap exceptionitu dan menampilkannya lewat `view.tampilkanPeringatan`. Aturan bisnis berada di
service, bukan di view atau controller.

**3. Mengembalikan buku setelah jatuh tempo, lalu membuka tab Buku**

Peminjaman id 8 (Budi Santoso, BD-001, jatuh tempo 02/10/2026) saya kembalikan dengan tanggal kembali 18/12/2026. Muncul pesan: "Sistem Basis Data" dikembalikan, denda Rp77.000 (77 hari terlambat × Rp1.000 per hari). Setelah membuka tab Buku, stok BD-001 berubah dari 0 menjadi 1 tanpa menekan tombol apa pun.

Penyebabnya, stok sudah diperbarui oleh `PeminjamanService.kembalikan` saat pengembalian dicatat (denda dihitung dan stok bertambah dalam proses yang sama). Tab Buku hanya menampilkan data terbaru: `JendelaUtama` mendengarkan event `stateChanged` pada`halamanTab`, sehingga setiap tab dibuka, `aksiSaatDibuka` memanggil`BukuController.segarkan()` yang memuat ulang data dari database.


---

## Jawaban Eksperimen Tugas 2

**1. Status Terlambat pada 01/09/2026 sampai 30/09/2026**

Pada 18/12/2026, hasilnya 4 transaksi (id 3, 4, 6, 8) dengan total denda Rp0.

![Laporan status Terlambat](laporan-terlambat.png)

Hasil dapat berbeda pada hari lain karena status Terlambat tidak disimpan di database. Status dihitung setiap laporan dibuka dengan kondisi `tanggal_kembali IS NULL AND jatuh_tempo < ?`, dengan parameter `LocalDate.now()` (hari ini). Contohnya pada 10/09/2026 belum ada yang terlambat, dan pada 20/09/2026 baru id 3 dan 4 yang terlambat. Makin lama waktu berlalu, makin banyak peminjaman yang belum kembali berstatus Terlambat. Denda Rp0 karena denda baru dihitung dan disimpan saat buku dikembalikan.

**2. Ekspor CSV dan rumus SUM di Excel**

Ya, kolom Denda dapat dijumlahkan dengan SUM. Rumus `=SUM(I2:I9)` menghasilkan 6000,
sama dengan total denda di aplikasi (Rp6.000). Alasannya:

- `EksporCsv` menulis denda sebagai angka mentah (`3000`), bukan teks `Rp3.000`,
  karena TableModel menyimpan denda bertipe `Long`. Format rupiah hanya dibuat saat
  tampil oleh `RupiahRenderer`.
- Pemisah titik koma (`;`) membuat kolom terpisah dengan benar di Excel berlokal Indonesia.
- Penanda BOM UTF-8 membuat huruf terbaca benar.

![CSV di Excel](csv-excel.png)

**3. Cetak dengan Microsoft Print to PDF**

- Judul pada PDF: "SiPerpus, Daftar Peminjaman 01/09/2026 sampai 30/09". Judulnya
  terpotong di tepi kanan halaman sehingga "/2026" tidak tampil, karena teks judul
  lebih panjang daripada lebar halaman.
- Nomor halaman: "Halaman 1", tampil di tengah bagian bawah halaman.

Judul dibentuk di `LaporanController.cetak()` lalu diteruskan ke `JTable.print` sebagai
header, sedangkan nomor halaman ditambahkan otomatis oleh `JTable.print` di footer.

![Hasil cetak PDF](hasil-cetak.png)

---

## Test Results

Semua test lulus (39 test).

![Test Results](TestResults.png)

---

## Deklarasi Penggunaan AI

Saya menggunakan Claude (Anthropic) untuk:

- menjelaskan isi modul dan ringkasan langkah pengerjaan tugas,
- menelusuri error koneksi MySQL ("Communications link failure") dan cara mereset
  database dengan phpMyAdmin,
- membantu menyelesaikan masalah Git dan GitHub (push ditolak, rebase, memilih file
  yang diunggah),
- menjelaskan cara mengerjakan eksperimen (ekspor CSV dan SUM di Excel, cetak ke PDF),
- menyusun draf jawaban eksperimen dan kerangka README ini.

Kode proyek berasal dari modul dan folder kode Pertemuan 14. Saya menjalankan aplikasi
dan test sendiri, serta mencocokkan jawaban eksperimen dengan hasil yang tampil di
aplikasi saya.
