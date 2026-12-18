package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

/**
 * Halaman transaksi peminjaman dan pengembalian.
 * Versi ini menyusun tampilan lewat kode (tanpa file .form).
 */
public class PanelPeminjaman extends JPanel {

    // Dibuat sebelum initComponents() karena dipakai sebagai model JTable
    private final BarisLaporanTableModel model = new BarisLaporanTableModel();

    private JLabel peminjamanBaruLabel;
    private JLabel anggotaLabel;
    private JComboBox<Anggota> anggotaCombo;
    private JLabel tanggalPinjamLabel;
    private JTextField tanggalPinjamField;
    private JLabel bukuLabel;
    private JComboBox<Buku> bukuCombo;
    private JButton pinjamButton;
    private JLabel belumKembaliLabel;
    private JTable peminjamanTable;
    private JLabel tanggalKembaliLabel;
    private JTextField tanggalKembaliField;
    private JButton kembalikanButton;
    private JLabel statusLabel;

    /** Membuat panel baru. */
    public PanelPeminjaman() {
        initComponents();
        peminjamanBaruLabel.putClientProperty("FlatLaf.styleClass", "h4");
        belumKembaliLabel.putClientProperty("FlatLaf.styleClass", "h4");
        anggotaCombo.setRenderer(new PenampilPilihan());
        bukuCombo.setRenderer(new PenampilPilihan());
        tanggalPinjamField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        tanggalKembaliField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        peminjamanTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(220);
        // Tombol Kembalikan hanya aktif jika ada baris yang dipilih
        peminjamanTable.getSelectionModel().addListSelectionListener(
                e -> kembalikanButton.setEnabled(peminjamanTable.getSelectedRow() >= 0));
    }

    private void initComponents() {
        setLayout(new BorderLayout(0, 16));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // ---- atasPanel (North): form peminjaman baru ----
        peminjamanBaruLabel = new JLabel("Peminjaman baru");
        anggotaLabel = new JLabel("Anggota");
        anggotaCombo = new JComboBox<>(new DefaultComboBoxModel<Anggota>());
        tanggalPinjamLabel = new JLabel("Tanggal pinjam");
        tanggalPinjamField = new JTextField(10);
        bukuLabel = new JLabel("Buku");
        bukuCombo = new JComboBox<>(new DefaultComboBoxModel<Buku>());
        pinjamButton = new JButton("Pinjam");

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(3, 4, 3, 4);
        c.anchor = GridBagConstraints.WEST;

        c.gridy = 0;
        c.gridx = 0;
        c.weightx = 0;
        c.fill = GridBagConstraints.NONE;
        formPanel.add(anggotaLabel, c);
        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(anggotaCombo, c);
        c.gridx = 2;
        c.weightx = 0;
        c.fill = GridBagConstraints.NONE;
        formPanel.add(tanggalPinjamLabel, c);
        c.gridx = 3;
        formPanel.add(tanggalPinjamField, c);

        c.gridy = 1;
        c.gridx = 0;
        formPanel.add(bukuLabel, c);
        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(bukuCombo, c);
        c.gridx = 3;
        c.weightx = 0;
        c.fill = GridBagConstraints.NONE;
        formPanel.add(pinjamButton, c);

        JPanel atasPanel = new JPanel(new BorderLayout(0, 6));
        atasPanel.add(peminjamanBaruLabel, BorderLayout.NORTH);
        atasPanel.add(formPanel, BorderLayout.CENTER);
        add(atasPanel, BorderLayout.NORTH);

        // ---- tengahPanel (Center): tabel dan form pengembalian ----
        belumKembaliLabel = new JLabel("Buku yang belum dikembalikan");
        peminjamanTable = new JTable(model);

        tanggalKembaliLabel = new JLabel("Tanggal kembali");
        tanggalKembaliField = new JTextField(10);
        kembalikanButton = new JButton("Kembalikan");
        kembalikanButton.setEnabled(false);
        statusLabel = new JLabel(" ");

        JPanel kembaliPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        kembaliPanel.add(tanggalKembaliLabel);
        kembaliPanel.add(tanggalKembaliField);
        kembaliPanel.add(kembalikanButton);

        JPanel bawahPanel = new JPanel(new BorderLayout(0, 8));
        bawahPanel.add(kembaliPanel, BorderLayout.NORTH);
        bawahPanel.add(statusLabel, BorderLayout.SOUTH);

        JPanel tengahPanel = new JPanel(new BorderLayout(0, 6));
        tengahPanel.add(belumKembaliLabel, BorderLayout.NORTH);
        tengahPanel.add(new JScrollPane(peminjamanTable), BorderLayout.CENTER);
        tengahPanel.add(bawahPanel, BorderLayout.SOUTH);
        add(tengahPanel, BorderLayout.CENTER);
    }

    // ---- Dipanggil PeminjamanController ----

    public void setTanggal(String teks) {
        tanggalPinjamField.setText(teks);
        tanggalKembaliField.setText(teks);
    }

    public JButton getPinjamButton() {
        return pinjamButton;
    }

    public JButton getKembalikanButton() {
        return kembalikanButton;
    }

    public Anggota getAnggotaTerpilih() {
        return (Anggota) anggotaCombo.getSelectedItem();
    }

    public Buku getBukuTerpilih() {
        return (Buku) bukuCombo.getSelectedItem();
    }

    public String getTanggalPinjam() {
        return tanggalPinjamField.getText();
    }

    public String getTanggalKembali() {
        return tanggalKembaliField.getText();
    }

    /** Baris yang dipilih di tabel, atau null jika belum ada yang dipilih. */
    public BarisLaporan getPeminjamanTerpilih() {
        int baris = peminjamanTable.getSelectedRow();
        if (baris < 0) {
            return null;
        }
        return model.getBaris(peminjamanTable.convertRowIndexToModel(baris));
    }

    /** Mengisi kedua Combo Box. Pilihan sebelumnya dipertahankan jika masih ada. */
    public void tampilkanPilihan(List<Anggota> daftarAnggota, List<Buku> daftarBuku) {
        int idAnggota = getAnggotaTerpilih() == null ? -1 : getAnggotaTerpilih().id();
        int idBuku = getBukuTerpilih() == null ? -1 : getBukuTerpilih().id();

        DefaultComboBoxModel<Anggota> modelAnggota =
                (DefaultComboBoxModel<Anggota>) anggotaCombo.getModel();
        modelAnggota.removeAllElements();
        for (Anggota a : daftarAnggota) {
            modelAnggota.addElement(a);
            if (a.id() == idAnggota) {
                modelAnggota.setSelectedItem(a);
            }
        }

        DefaultComboBoxModel<Buku> modelBuku = (DefaultComboBoxModel<Buku>) bukuCombo.getModel();
        modelBuku.removeAllElements();
        for (Buku b : daftarBuku) {
            modelBuku.addElement(b);
            if (b.id() == idBuku) {
                modelBuku.setSelectedItem(b);
            }
        }
    }

    public void tampilkanPeminjamanAktif(List<BarisLaporan> baris, LocalDate acuan) {
        model.setData(baris, acuan);
        kembalikanButton.setEnabled(false);
        statusLabel.setText(baris.size() + " buku belum dikembalikan");
    }

    public void tampilkanInfo(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    public void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Kesalahan", JOptionPane.ERROR_MESSAGE);
    }

    public boolean konfirmasi(String pertanyaan) {
        return JOptionPane.showConfirmDialog(this, pertanyaan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }

    /** Penampil teks untuk kedua Combo Box. */
    private static class PenampilPilihan extends DefaultListCellRenderer {

        @Override
        public Component getListCellRendererComponent(JList<?> list, Object nilai, int indeks,
                boolean terpilih, boolean fokus) {
            String teks = "";
            if (nilai instanceof Anggota a) {
                teks = a.npm() + "  " + a.nama();
            } else if (nilai instanceof Buku b) {
                teks = b.kode() + "  " + b.judul() + " (stok " + b.stok() + ")";
            }
            return super.getListCellRendererComponent(list, teks, indeks, terpilih, fokus);
        }
    }
}
