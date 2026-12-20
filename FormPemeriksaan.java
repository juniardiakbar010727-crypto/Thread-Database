import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class FormPemeriksaan extends JFrame {
    private final PemeriksaanDAO dao = new PemeriksaanDAO();
    private final ExecutorService dbExecutor = Executors.newSingleThreadExecutor();

    private final JTextField keluhanField = new JTextField(20);
    private final JButton simpanBtn = new JButton("Simpan");
    private final JButton muatUlangBtn = new JButton("Refresh");
    private final JButton hapusBtn = new JButton("Hapus Terpilih");
    private final JLabel statusLabel = new JLabel("Siap");
    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> daftarList = new JList<>(listModel);

    public FormPemeriksaan() {
        super("Tugas 3D - Thread & JDBC");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(540, 360);
        setLocationRelativeTo(null);

        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        atas.add(new JLabel("Keluhan:"));
        atas.add(keluhanField);
        atas.add(simpanBtn);
        atas.add(muatUlangBtn);

        JPanel bawah = new JPanel(new BorderLayout(8, 8));
        bawah.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
        bawah.add(statusLabel, BorderLayout.WEST);
        bawah.add(hapusBtn, BorderLayout.EAST);

        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(daftarList), BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);

        simpanBtn.addActionListener(e -> simpanData());
        muatUlangBtn.addActionListener(e -> muatDataAsync());
        hapusBtn.addActionListener(e -> hapusData());

        muatDataAsync();
    }

    private void setSedangProses(boolean sibuk, String pesan) {
        simpanBtn.setEnabled(!sibuk);
        muatUlangBtn.setEnabled(!sibuk);
        hapusBtn.setEnabled(!sibuk);
        statusLabel.setText(pesan);
    }

    private void simpanData() {
        String keluhan = keluhanField.getText().trim();
        if (keluhan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Keluhan tidak boleh kosong.");
            return;
        }

        setSedangProses(true, "Saving...");

        dbExecutor.submit(() -> {
            try {
                dao.tambahDenganTransaksi(keluhan);
                List<String> dataTerbaru = dao.ambilSemua();
                SwingUtilities.invokeLater(() -> {
                    tampilkanData(dataTerbaru);
                    keluhanField.setText("");
                    setSedangProses(false, "Tersimpan.");
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    setSedangProses(false, "Gagal menyimpan.");
                    JOptionPane.showMessageDialog(this, ex.getMessage());
                });
            }
        });
    }

    private void muatDataAsync() {
        setSedangProses(true, "Memuat...");
        dbExecutor.submit(() -> {
            try {
                List<String> dataTerbaru = dao.ambilSemua();
                SwingUtilities.invokeLater(() -> {
                    tampilkanData(dataTerbaru);
                    setSedangProses(false, "Siap");
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    setSedangProses(false, "Gagal memuat.");
                    JOptionPane.showMessageDialog(this, ex.getMessage());
                });
            }
        });
    }

    private void hapusData() {
        String terpilih = daftarList.getSelectedValue();
        if (terpilih == null) {
            return;
        }

        String id = terpilih.substring(1, terpilih.indexOf(" |")).trim();
        setSedangProses(true, "Menghapus...");

        dbExecutor.submit(() -> {
            try {
                dao.hapusById(id);
                List<String> dataTerbaru = dao.ambilSemua();
                SwingUtilities.invokeLater(() -> {
                    tampilkanData(dataTerbaru);
                    setSedangProses(false, "Terhapus.");
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    setSedangProses(false, "Gagal menghapus.");
                    JOptionPane.showMessageDialog(this, ex.getMessage());
                });
            }
        });
    }

    private void tampilkanData(List<String> data) {
        listModel.clear();
        for (String baris : data) {
            listModel.addElement(baris);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormPemeriksaan().setVisible(true));
    }
}