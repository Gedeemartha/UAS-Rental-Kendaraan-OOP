package view;

import controller.VehicleController;
import model.Vehicle;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class VehicleForm extends JFrame {

private VehicleController controller = new VehicleController();
private DefaultTableModel tableModel;
private int currentPage = 1;
private final int PAGE_SIZE = 5;

private JTextField txtPlate, txtBrand, txtPrice, txtSearch;
private JComboBox<String> cmbType;
private JButton btnSimpan, btnBatal, btnHapus, btnCari, btnPrev, btnNext;
private JTable table;
private JLabel lblPage;

public VehicleForm() {
    setTitle("Master Kendaraan");
    setSize(750, 500);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    buildUI();
    loadData();
}

private void buildUI() {
    JPanel pInput = new JPanel(new java.awt.GridLayout(6, 2, 5, 5));
    pInput.setBorder(BorderFactory.createTitledBorder("Input Data Kendaraan"));

    pInput.add(new JLabel("Plat Nomor:")); txtPlate = new JTextField(); pInput.add(txtPlate);
    pInput.add(new JLabel("Merek:")); txtBrand = new JTextField(); pInput.add(txtBrand);
    pInput.add(new JLabel("Tipe:")); 
    cmbType = new JComboBox<>(new String[]{"Mobil", "Motor", "Truck"});
    pInput.add(cmbType);
    pInput.add(new JLabel("Harga/Hari (Rp):")); txtPrice = new JTextField(); pInput.add(txtPrice);

    JPanel pBtn = new JPanel(new java.awt.FlowLayout());
    btnSimpan = new JButton("Simpan"); btnBatal = new JButton("Batal"); btnHapus = new JButton("Hapus");
    pBtn.add(btnSimpan); pBtn.add(btnBatal); pBtn.add(btnHapus);
    pInput.add(new JLabel()); pInput.add(pBtn);

    JPanel pSearch = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
    pSearch.add(new JLabel("Cari:")); txtSearch = new JTextField(15);
    btnCari = new JButton("Cari");
    pSearch.add(txtSearch); pSearch.add(btnCari);

    String[] cols = {"ID", "Plat", "Merek", "Tipe", "Harga/Hari", "Status"};
    tableModel = new DefaultTableModel(cols, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    table = new JTable(tableModel);

    JPanel pPage = new JPanel(new java.awt.FlowLayout());
    btnPrev = new JButton("<< Prev"); lblPage = new JLabel("Hal 1"); btnNext = new JButton("Next >>");
    pPage.add(btnPrev); pPage.add(lblPage); pPage.add(btnNext);

    setLayout(new java.awt.BorderLayout(5, 5));
    add(pInput, java.awt.BorderLayout.NORTH);
    JPanel pCenter = new JPanel(new java.awt.BorderLayout());
    pCenter.add(pSearch, java.awt.BorderLayout.NORTH);
    pCenter.add(new JScrollPane(table), java.awt.BorderLayout.CENTER);
    pCenter.add(pPage, java.awt.BorderLayout.SOUTH);
    add(pCenter, java.awt.BorderLayout.CENTER);

    btnSimpan.addActionListener(e -> simpan());
    btnBatal.addActionListener(e -> clearForm());
    btnHapus.addActionListener(e -> hapus());
    btnCari.addActionListener(e -> cari());
    btnPrev.addActionListener(e -> { if (currentPage > 1) { currentPage--; loadData(); } });
    btnNext.addActionListener(e -> {
        if (currentPage < controller.totalHalaman(PAGE_SIZE)) { currentPage++; loadData(); }
    });
    table.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent e) {
            int row = table.getSelectedRow();
            if (row >= 0) {
                txtPlate.setText(tableModel.getValueAt(row, 1).toString());
                txtBrand.setText(tableModel.getValueAt(row, 2).toString());
                cmbType.setSelectedItem(tableModel.getValueAt(row, 3).toString());
                txtPrice.setText(tableModel.getValueAt(row, 4).toString());
            }
        }
    });
}

private void loadData() {
    tableModel.setRowCount(0);
    List<Vehicle> list = controller.kendaraanPerHalaman(currentPage, PAGE_SIZE);
    for (Vehicle v : list) {
        tableModel.addRow(new Object[]{
            v.getVehicleID(), v.getPlateNumber(), v.getBrand(),
            v.getType(), v.getPricePerDay(), v.getStatus()
        });
    }
    int total = controller.totalHalaman(PAGE_SIZE);
    lblPage.setText("Hal " + currentPage + "/" + Math.max(1, total));
    btnPrev.setEnabled(currentPage > 1);
    btnNext.setEnabled(currentPage < total);
}

private void simpan() {
    String msg = controller.tambahKendaraan(
        txtPlate.getText().trim(), txtBrand.getText().trim(),
        cmbType.getSelectedItem().toString(), txtPrice.getText().trim()
    );
    JOptionPane.showMessageDialog(this, msg);
    clearForm(); loadData();
}

private void hapus() {
    int row = table.getSelectedRow();
    if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data dahulu!"); return; }
    int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
    int ok = JOptionPane.showConfirmDialog(this, "Hapus kendaraan ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
    if (ok == JOptionPane.YES_OPTION) {
        JOptionPane.showMessageDialog(this, controller.hapusKendaraan(id));
        loadData();
    }
}

private void cari() {
    tableModel.setRowCount(0);
    for (Vehicle v : controller.cariKendaraan(txtSearch.getText().trim())) {
        tableModel.addRow(new Object[]{
            v.getVehicleID(), v.getPlateNumber(), v.getBrand(),
            v.getType(), v.getPricePerDay(), v.getStatus()
        });
    }
}

private void clearForm() {
    txtPlate.setText(""); txtBrand.setText(""); txtPrice.setText("");
    cmbType.setSelectedIndex(0); table.clearSelection();
}

}