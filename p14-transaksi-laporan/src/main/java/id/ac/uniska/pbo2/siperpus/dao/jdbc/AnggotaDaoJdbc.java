package id.ac.uniska.pbo2.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.siperpus.config.Database;
import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/** Implementasi AnggotaDao dengan MySQL. */
public class AnggotaDaoJdbc implements AnggotaDao {

    private static final String SELECT = "SELECT id, npm, nama, prodi, email FROM anggota ";

    @Override
    public List<Anggota> semua() {
        return query(SELECT + "ORDER BY npm");
    }

    @Override
    public List<Anggota> cari(String kataKunci) {
        String pola = "%" + kataKunci + "%";
        return query(SELECT + "WHERE npm LIKE ? OR nama LIKE ? ORDER BY npm", pola, pola);
    }

    @Override
    public Anggota cariId(int id) {
        return query(SELECT + "WHERE id = ?", id).stream().findFirst().orElse(null);
    }

    @Override
    public Anggota cariNpm(String npm) {
        return query(SELECT + "WHERE npm = ?", npm).stream().findFirst().orElse(null);
    }

    @Override
    public Anggota tambah(Anggota a) {
        String sql = "INSERT INTO anggota (npm, nama, prodi, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            isi(ps, a.npm(), a.nama(), a.prodi(), a.email());
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return a.denganId(kunci.getInt(1));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Anggota gagal disimpan.", e);
        }
    }

    @Override
    public void ubah(Anggota a) {
        jalankan("UPDATE anggota SET npm = ?, nama = ?, prodi = ?, email = ? WHERE id = ?",
                "Anggota gagal diperbarui.", a.npm(), a.nama(), a.prodi(), a.email(), a.id());
    }

    @Override
    public void hapus(int id) {
        jalankan("DELETE FROM anggota WHERE id = ?", "Anggota gagal dihapus.", id);
    }

    private List<Anggota> query(String sql, Object... parameter) {
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            isi(ps, parameter);
            try (ResultSet rs = ps.executeQuery()) {
                List<Anggota> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(new Anggota(rs.getInt("id"), rs.getString("npm"),
                            rs.getString("nama"), rs.getString("prodi"), rs.getString("email")));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data anggota gagal dibaca.", e);
        }
    }

    private void jalankan(String sql, String pesanGagal, Object... parameter) {
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            isi(ps, parameter);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException(pesanGagal, e);
        }
    }

    private static void isi(PreparedStatement ps, Object... parameter) throws SQLException {
        for (int i = 0; i < parameter.length; i++) {
            ps.setObject(i + 1, parameter[i]);
        }
    }
}