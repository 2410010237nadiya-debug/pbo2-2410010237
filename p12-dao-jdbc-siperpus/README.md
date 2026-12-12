# P12 - Integrasi GUI dan Database dengan DAO (SiPerpus)

## Jawaban Eksperimen Praktikum 6

**1. Menambahkan satu buku, menutup aplikasi, lalu menjalankan lagi**
Buku yang saya tambahkan tetap ada setelah aplikasi dibuka kembali. Ini karena `BukuDaoJdbc` menyimpan data ke tabel `buku` di MySQL. Pada Pertemuan 10, data hanya disimpan di `List` dalam memori (`BukuDaoMemori`), sehingga hilang atau kembali ke data contoh setiap aplikasi ditutup.

**2. Menghapus buku PBO-001**
Penghapusan ditolak karena PBO-001 sudah memiliki riwayat di tabel peminjaman, dan foreign key di MySQL melarang baris yang masih dipakai untuk dihapus. MySQL melempar `SQLIntegrityConstraintViolationException`. Exception itu ditangkap di `BukuDaoJdbc.hapus()` lalu dibungkus menjadi `DataAksesException` dengan pesan "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman." Pesan tersebut sampai ke pengguna melalui method `jalankan()` di `BukuController`, yang memanggil `view.tampilkanKesalahan()`. Jadi pesan berasal dari DAO, bukan dari view.

**3. Menghentikan MySQL di Laragon, lalu klik Cari**
Muncul dialog kesalahan "Data buku gagal dibaca." disertai detail penyebab "Communications link failure". Aplikasi tidak berhenti karena `SQLException` dibungkus menjadi `DataAksesException` di method `query()`, lalu ditangkap oleh `jalankan()` di controller dan ditampilkan sebagai pesan. Setelah MySQL dijalankan kembali, tombol Cari berfungsi normal.

**4. Menjalankan UPDATE di HeidiSQL, lalu klik Cari**
Tabel langsung berubah karena aplikasi tidak menyimpan salinan data. Setiap klik Cari memanggil `muatData()`, lalu DAO menjalankan `SELECT` baru ke database. Jadi data yang tampil selalu data terbaru di MySQL, termasuk perubahan yang dilakukan dari luar aplikasi.

**5. Mengganti kembali menjadi `BukuDaoMemori.denganContoh()` saat MySQL mati**
Aplikasi tetap berjalan normal karena `BukuDaoMemori` tidak memakai database sama sekali. Datanya ada di `List` dalam memori. Ini menunjukkan bahwa view dan controller tidak bergantung pada implementasi DAO, hanya pada interface `BukuDao`.

## Deklarasi Penggunaan AI

**Alat yang dipakai:** Claude AI

**Keperluan:**
- Membantu memahami langkah-langkah Modul P12, terutama alur DAO, `Database`, dan `DataAksesException`.
- Membantu menyusun kalimat jawaban eksperimen Praktikum 6.
- Membantu menelusuri masalah Git, yaitu README yang ter-commit berisi teks P10 dan `config.properties` yang ikut ter-commit.

**Dikerjakan sendiri:** menyalin proyek dari P10, menulis kode program mengikuti modul, menjalankan aplikasi dan MySQL di Laragon, serta mengamati hasil kelima eksperimen.
