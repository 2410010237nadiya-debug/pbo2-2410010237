package id.ac.uniska.pbo2.siperpus.dao.memori;

import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.util.ArrayList;
import java.util.List;

/** Buatan ulang: ganti dengan BukuDaoMemori.java dari Pertemuan 10. */
public class BukuDaoMemori implements BukuDao {

    private final List<Buku> daftar = new ArrayList<>();
    private int idTerakhir = 0;

    @Override
    public Buku tambah(Buku buku) {
        Buku baru = buku.denganId(++idTerakhir);
        daftar.add(baru);
        return baru;
    }

    @Override
    public Buku cariId(int id) {
        return daftar.stream().filter(b -> b.id() == id).findFirst().orElse(null);
    }

    @Override
    public void ubah(Buku buku) {
        daftar.replaceAll(b -> b.id() == buku.id() ? buku : b);
    }
}