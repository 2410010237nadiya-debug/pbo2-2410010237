# P11 - Akses Database dengan JDBC

## Keluaran CrudAnggotaKonsol
<img width="959" height="538" alt="crud-anggota" src="https://github.com/user-attachments/assets/75ce18d4-ef4c-4b95-8494-8f704150c212" />

## Jawaban Eksperimen Praktikum 6
**1.**1. Laragon di-Stop lalu menjalankan `UjiKoneksi`**
Program mencetak "Koneksi gagal: Communications link failure" disertai keterangan bahwadriver tidak menerima paket apa pun dari server. Ini terjadi karena server MySQL tidakberjalan, sehingga `DriverManager.getConnection` tidak bisa terhubung ke `localhost:3306`.`SQLException` yang muncul ditangkap oleh blok `catch` di `UjiKoneksi`, jadi programberakhir dengan pesan yang rapi, bukan crash.

**2. `config.properties` diganti nama menjadi `config.txt`**
Muncul `IllegalStateException` dengan pesan "File config.properties tidak ditemukan.Salin config.example.properties menjadi config.properties." Exception ini dilempar darimethod `bacaKonfigurasi()` di kelas `KoneksiDatabase` (baris 35), yang dipanggil olehmethod `buka()` (baris 26) dan dipanggil lagi dari `UjiKoneksi.main` (baris 11). Karena`UjiKoneksi` hanya menangkap `SQLException`, exception ini tidak tertangkap sehinggaprogram berhenti dan Maven melaporkan BUILD FAILURE. Berbeda dengan eksperimen 1 yangberakhir BUILD SUCCESS karena `SQLException`-nya ditangkap oleh `catch`.

**3. Kode `PBO-101` diganti `PBO-001` di `CrudBukuKonsol`**
INSERT ditolak dan program berhenti dengan`SQLIntegrityConstraintViolationException`berpesan "Duplicate entry 'PBO-001' for key 'buku.kode'". Constraint yang bekerja adalah`UNIQUE` pada kolom `kode` di tabel `buku`. Kode PBO-001 sudah dipakai buku "Core JavaFundamentals", sehingga MySQL menolak data dengan kode ganda. Exception muncul saat`executeUpdate()` dipanggil di method `tambah`, dan karena tidak ditangkap, program berakhir dengan BUILD FAILURE sebelum sempat mencetak "Buku baru disimpan".

**4. Baris `ps.setString(1, "%" + kata + "%")` dihapus di `cariJudul`**
Program berjalan sampai "Stok diubah", lalu berhenti dengan `SQLException` berpesan "No valuespecified for parameter 1". Query `... WHERE judul LIKE ?` mengandung satu tanda tanya,tetapi nilainya tidak pernah diisi, sehingga `executeQuery()` tidak bisa dijalankan.Ini menunjukkan bahwa setiap parameter `?` pada `PreparedStatement` wajib diisi sebelum query dieksekusi. Karena program berhenti sebelum `hapus(id)`, buku uji PBO-101 tertinggal di database.


## Deklarasi Penggunaan AI
- Alat: Claude (Anthropic)
- Keperluan:
  - Membantu memahami instruksi latihan mandiri (CRUD Anggota) dan struktur method pada modul P11.
  - Membantu membuat kode `CrudAnggotaKonsol.java` (method `tambah`, `tampilkanSemua`, `cariNama`, `ubahEmail`, `hapusNpm`, dan `main`) dengan pola yang sama seperti `CrudBukuKonsol`. 
  - Membantu menjelaskan penyebab penolakan penghapusan anggota 2410010001 (foreign key `fk_peminjaman_anggota`).
  - Membantu menyusun kalimat jawaban eksperimen Praktikum 6.
  
- Dikerjakan sendiri: menjalankan program dan keempat eksperimen Praktikum 6, mengamati hasilnya, mengambil screenshot, serta mengatur proyek, database, dan push ke GitHub.
  

