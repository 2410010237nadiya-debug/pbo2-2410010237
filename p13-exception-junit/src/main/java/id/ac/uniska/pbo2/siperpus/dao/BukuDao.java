package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.Buku;

/** Buatan ulang: ganti dengan BukuDao.java dari Pertemuan 10. */
public interface BukuDao {

    Buku tambah(Buku buku);

    Buku cariId(int id);

    void ubah(Buku buku);
}