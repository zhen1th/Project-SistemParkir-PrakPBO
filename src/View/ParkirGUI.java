package View;

import Controller.ParkirController;
import Controller.MonitorThread;
import java.lang.ModuleLayer.Controller;
import Model.Connector;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.ResultSet;

public class ParkirGUI extends JFrame {
    private ParkirController controller;
    private MonitorThread monitor;
    private Thread threadMonitor;

    private JComboBox<String> comboJenis;
    private JTextField txtPlat;
    private JButton btnMasuk, btnKeluar;
    private JTable table;
    private DefaultTableModel model;

    public ParkirGUI() {
        controller = new ParkirController();
        Connector.connect();

        monitor = new MonitorThread();
        threadMonitor = new Thread(monitor);
        threadMonitor.start();

        setTitle("Sistem Parkir Sederhana");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
        refreshTable();
        setVisible(true);
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // Panel input
        JPanel panelInput = new JPanel(new FlowLayout());
        panelInput.add(new JLabel("Jenis:"));
        comboJenis = new JComboBox<>(new String[]{"Mobil", "Motor"});
        panelInput.add(comboJenis);
        panelInput.add(new JLabel("Plat:"));
        txtPlat = new JTextField(10);
        panelInput.add(txtPlat);
        btnMasuk = new JButton("Masuk");
        btnKeluar = new JButton("Keluar");
        panelInput.add(btnMasuk);
        panelInput.add(btnKeluar);
        add(panelInput, BorderLayout.NORTH);

        // Tabel laporan
        model = new DefaultTableModel(new String[]{"Plat", "Jenis", "Masuk", "Keluar", "Biaya"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Tombol refresh
        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> refreshTable());
        add(btnRefresh, BorderLayout.SOUTH);

        // Event handlers
        btnMasuk.addActionListener(e -> {
            String jenis = (String) comboJenis.getSelectedItem();
            String plat = txtPlat.getText().trim().toUpperCase();
            if (controller.masuk(jenis, plat)) {
                JOptionPane.showMessageDialog(this, "✅ " + jenis + " " + plat + " masuk");
                txtPlat.setText("");
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Gagal! Plat sudah parkir atau kosong.");
            }
        });

        btnKeluar.addActionListener(e -> {
            String plat = txtPlat.getText().trim().toUpperCase();
            double biaya = controller.keluar(plat);
            if (biaya >= 0) {
                JOptionPane.showMessageDialog(this, String.format("🚗 %s keluar, bayar Rp %,.0f", plat, biaya));
                txtPlat.setText("");
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Plat tidak ditemukan atau sudah keluar.");
            }
        });
    }

    private void refreshTable() {
        model.setRowCount(0);
        try {
            // Tampilkan semua data (aktif + riwayat)
            ResultSet rs = Connector.getLaporanRiwayat();
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("plat"),
                    rs.getString("jenis"),
                    rs.getString("masuk"),
                    rs.getString("keluar") == null ? "-" : rs.getString("keluar"),
                    rs.getDouble("biaya") == 0 ? "-" : String.format("Rp %,.0f", rs.getDouble("biaya"))
                });
            }
            // Tambahkan yang aktif (belum keluar)
            rs = Connector.getLaporanAktif();
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("plat"),
                    rs.getString("jenis"),
                    rs.getString("masuk"),
                    "Masih parkir",
                    "-"
                });
            }
        } catch (Exception e) {}
    }
}