package id.ac.uniska.pbo2.siperpus.dao.memori;

import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.util.ArrayList;
import java.util.List;

/** Penyimpanan buku di memori, dipakai untuk pengujian. */
public class BukuDaoMemori implements BukuDao {

    private final List<Buku> daftar = new ArrayList<>();
    private int idTerakhir = 0;

    @Override
    public List<Buku> semua() {
        return new ArrayList<>(daftar);
    }

    @Override
    public List<Buku> cari(String kataKunci) {
        String kunci = kataKunci.toLowerCase();
        return daftar.stream()
                .filter(b -> b.kode().toLowerCase().contains(kunci)
                        || b.judul().toLowerCase().contains(kunci)
                        || b.penulis().toLowerCase().contains(kunci))
                .toList();
    }

    @Override
    public Buku cariId(int id) {
        return daftar.stream().filter(b -> b.id() == id).findFirst().orElse(null);
    }

    @Override
    public Buku cariKode(String kode) {
        return daftar.stream().filter(b -> b.kode().equalsIgnoreCase(kode)).findFirst().orElse(null);
    }

    @Override
    public Buku tambah(Buku buku) {
        Buku baru = buku.denganId(++idTerakhir);
        daftar.add(baru);
        return baru;
    }

    @Override
    public void ubah(Buku buku) {
        daftar.replaceAll(b -> b.id() == buku.id() ? buku : b);
    }

    @Override
    public void hapus(int id) {
        daftar.removeIf(b -> b.id() == id);
    }
}