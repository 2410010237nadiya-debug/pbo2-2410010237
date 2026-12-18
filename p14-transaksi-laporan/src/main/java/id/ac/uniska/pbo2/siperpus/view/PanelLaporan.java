package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.print.PrinterException;
import java.io.File;
import java.nio.file.Path;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.TableModel;

/**
 * Halaman laporan: daftar peminjaman dan rekap per buku.
 * Versi ini menyusun tampilan lewat kode (tanpa file .form).
 */
public class PanelLaporan extends JPanel {

    // Dibuat sebelum initComponents() karena dipakai sebagai model kedua JTable
    private final BarisLaporanTableModel peminjamanModel = new BarisLaporanTableModel();
    private final RekapBukuTableModel rekapModel = new RekapBukuTableModel();

    private JTextField dariField;
    private JTextField sampaiField;
    private JComboBox<StatusPeminjaman> statusCombo;
    private JButton tampilkanButton;
    private JTabbedPane jenisLaporanTab;
    private JTable peminjamanTable;
    private JTable rekapTable;
    private JLabel ringkasanLabel;
    private JButton eksporButton;
    private JButton cetakButton;

    /** Membuat panel baru. */
    public PanelLaporan() {
        initComponents();
        dariField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        sampaiField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(200);
        rekapTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        rekapTable.getColumnModel().getColumn(1).setPreferredWidth(280);
    }

    private void initComponents() {
        setLayout(new BorderLayout(0, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // ---- penyaringPanel (North) ----
        dariField = new JTextField(10);
        sampaiField = new JTextField(10);
        statusCombo = new JComboBox<>(new DefaultComboBoxModel<>(StatusPeminjaman.values()));
        tampilkanButton = new JButton("Tampilkan");

        JPanel penyaringPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        penyaringPanel.add(new JLabel("Tanggal pinjam dari"));
        penyaringPanel.add(dariField);
        penyaringPanel.add(new JLabel("sampai"));
        penyaringPanel.add(sampaiField);
        penyaringPanel.add(new JLabel("Status"));
        penyaringPanel.add(statusCombo);
        penyaringPanel.add(tampilkanButton);
        add(penyaringPanel, BorderLayout.NORTH);

        // ---- jenisLaporanTab (Center) ----
        peminjamanTable = new JTable(peminjamanModel);
        rekapTable = new JTable(rekapModel);
        jenisLaporanTab = new JTabbedPane();
        jenisLaporanTab.addTab("Daftar Peminjaman", new JScrollPane(peminjamanTable));
        jenisLaporanTab.addTab("Rekap per Buku", new JScrollPane(rekapTable));
        add(jenisLaporanTab, BorderLayout.CENTER);

        // ---- bawahPanel (South) ----
        ringkasanLabel = new JLabel(" ");
        eksporButton = new JButton("Ekspor CSV");
        cetakButton = new JButton("Cetak");

        JPanel tombolPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
        tombolPanel.add(eksporButton);
        tombolPanel.add(cetakButton);

        JPanel bawahPanel = new JPanel(new BorderLayout());
        bawahPanel.add(ringkasanLabel, BorderLayout.WEST);
        bawahPanel.add(tombolPanel, BorderLayout.EAST);
        add(bawahPanel, BorderLayout.SOUTH);
    }

    // ---- Dipanggil LaporanController ----

    public void setRentang(String dari, String sampai) {
        dariField.setText(dari);
        sampaiField.setText(sampai);
    }

    public String getDari() {
        return dariField.getText();
    }

    public String getSampai() {
        return sampaiField.getText();
    }

    public StatusPeminjaman getStatus() {
        return (StatusPeminjaman) statusCombo.getSelectedItem();
    }

    public JButton getTampilkanButton() {
        return tampilkanButton;
    }

    public JButton getEksporButton() {
        return eksporButton;
    }

    public JButton getCetakButton() {
        return cetakButton;
    }

    public void tampilkanLaporan(List<BarisLaporan> peminjaman, List<RekapBuku> rekap,
            LocalDate acuan) {
        peminjamanModel.setData(peminjaman, acuan);
        rekapModel.setData(rekap);
    }

    public void tampilkanRingkasan(String teks) {
        ringkasanLabel.setText(teks);
    }

    /** Judul tab yang sedang terbuka, misalnya "Daftar Peminjaman". */
    public String getJudulLaporanAktif() {
        return jenisLaporanTab.getTitleAt(jenisLaporanTab.getSelectedIndex());
    }

    public TableModel getModelAktif() {
        return jenisLaporanTab.getSelectedIndex() == 0 ? peminjamanModel : rekapModel;
    }

    private JTable getTabelAktif() {
        return jenisLaporanTab.getSelectedIndex() == 0 ? peminjamanTable : rekapTable;
    }

    /** Dialog simpan file CSV. Mengembalikan null jika dibatalkan. */
    public Path pilihFileCsv(String namaAwal) {
        JFileChooser pemilih = new JFileChooser();
        pemilih.setDialogTitle("Simpan laporan");
        pemilih.setFileFilter(new FileNameExtensionFilter("File CSV (*.csv)", "csv"));
        pemilih.setSelectedFile(new File(namaAwal));
        if (pemilih.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        File file = pemilih.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".csv")) {
            file = new File(file.getParentFile(), file.getName() + ".csv");
        }
        if (file.exists() && !konfirmasi("File " + file.getName() + " sudah ada. Timpa?")) {
            return null;
        }
        return file.toPath();
    }

    /** Mencetak tabel yang sedang terbuka. Mengembalikan false jika pengguna membatalkan. */
    public boolean cetakTabelAktif(String judul) throws PrinterException {
        // Tanda petik dan kurung kurawal punya arti khusus pada MessageFormat
        String aman = judul.replace("'", "''").replace("{", "'{'");
        MessageFormat kepala = new MessageFormat(aman);
        MessageFormat kaki = new MessageFormat("Halaman {0}");
        return getTabelAktif().print(JTable.PrintMode.FIT_WIDTH, kepala, kaki);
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

    private boolean konfirmasi(String pertanyaan) {
        return JOptionPane.showConfirmDialog(this, pertanyaan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }
}