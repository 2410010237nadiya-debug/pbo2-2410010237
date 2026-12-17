# p13-exception-junit

Pertemuan 13: Exception Handling dan Unit Test
Nama : Nadiya Ramadani
NPM: 2410010237

Berisi aturan peminjaman, custom exception, unit test JUnit 5, dan method `perpanjang`.

## Hasil Test

33 test lulus tanpa mengubah file test.

![Test Results 33 test lulus](test-results.png)

## Catatan Eksperimen Praktikum 6

Sebelum diubah, semua 33 test lulus.

**Eksperimen 1: DENDA_PER_HARI saya ubah jadi 2000**

Ada 3 test yang gagal, yaitu test hitung denda untuk terlambat 1 hari dan 5 hari, serta test kembali terlambat. Misalnya yang diharapkan 1000, tapi hasilnya 2000. Ini karena test masih memakai aturan denda Rp1.000 per hari.

**Eksperimen 2: Math.max saya hapus**

Ada 1 test yang gagal, yaitu saat buku dikembalikan 2 hari sebelum jatuh tempo. Harusnya dendanya 0, tapi malah jadi -2000. Jadi Math.max berguna supaya denda tidak minus.

**Eksperimen 3: pengecekan sudahKembali() saya jadikan komentar**

Ada 1 test yang gagal, yaitu test mengembalikan dua kali. Test mengharapkan ada AturanPeminjamanException, tapi tidak ada yang dilempar. Artinya buku yang sama bisa dikembalikan dua kali.

**Eksperimen 4: @BeforeEach saya hapus**

Ada 8 test di PeminjamanServiceTest yang gagal, kebanyakan karena NullPointerException. Penyebabnya data untuk test tidak disiapkan, jadi service dan datanya masih null. Test hitung denda tetap lulus karena tidak butuh data tersebut.

Setelah setiap eksperimen, kodenya saya kembalikan seperti semula.

## Deklarasi Penggunaan AI

Saya memakai AI yaitu Claude (Anthropic) untuk:
- menyusun kode proyek dari modul, termasuk membuat ulang Buku, BukuDao, dan BukuDaoMemori;
- membantu memperbaiki struktur folder test di NetBeans;
- membantu menyusun catatan eksperimen dan README;
Eksperimen Praktikum 6 juga saya coba sendiri di NetBeans dan hasilnya sesuai dengan catatan.
