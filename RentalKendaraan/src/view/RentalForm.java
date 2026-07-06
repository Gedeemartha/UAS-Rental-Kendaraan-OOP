package view;

import controller.RentalController;
import controller.VehicleController;
import controller.CustomerController;
import model.Customer;
import model.Vehicle;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class RentalForm extends JFrame {

private RentalController controller = new RentalController();
private CustomerController customerController = new CustomerController();
private VehicleController vehicleController = new VehicleController();
private DefaultTableModel tableModel;
private int currentPage = 1;
private final int PAGE_SIZE = 5;

private JComboBox<Customer> cmbCustomer;
private JComboBox<Vehicle> cmbVehicle;
private JTextField txtStartDate, txtEndDate, txtTotalDays, txtSearch;
private JLabel lblHarga, lblTotal;
private JButton btnSimpan, btnBatal, btnSelesai, btnCari, btnPrev, btnNext;
private JTable table;
private JLabel lblPage;

public RentalForm() {
    setTitle("Transaksi Rental");
    setSize(850, 550);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    buildUI();
    loadData();
}

private void buildUI() {
    JPanel pInput = new JPanel(new java.awt.GridLayout(8, 2, 5, 5));
    pInput.setBorder(BorderFactory.createTitledBorder("Input Rental"));

    pInput.add(new JLabel("Customer:"));
    cmbCustomer = new JComboBox<>();
    for (Customer c : customerController.semuaCustomer()) cmbCustomer.addItem(c);
    pInput.add(cmbCustomer);

    pInput.add(new JLabel("Kendaraan:"));
    cmbVehicle = new JComboBox<>();
    for (Vehicle v : vehicleController.kendaraanTersedia()) cmbVehicle.addItem(v);
    pInput.add(cmbVehicle);

    pInput.add(new JLabel("Tanggal Mulai (YYYY-MM-DD):"));
    txtStartDate = new JTextField(); pInput.add(txtStartDate);

    pInput.add(new JLabel("Tanggal Selesai (YYYY-MM-DD):"));
    txtEndDate = new JTextField(); pInput.add(txtEndDate);

    pInput.add(new JLabel("Jumlah Hari:"));
    txtTotalDays = new JTextField(); pInput.add(txtTotalDays);

    pInput.add(new JLabel("Harga/Hari:"));
    lblHarga = new JLabel("Rp 0");
    pInput.add(lblHarga);

    pInput.add(new JLabel("Estimasi Total:"));
    lblTotal = new JLabel("Rp 0");
    pInput.add(lblTotal);

    JPanel pBtn = new JPanel(new java.awt.FlowLayout());
    btnSimpan = new JButton("Simpan Rental");
    btnBatal = new JButton("Batal");
    btnSelesai = new JButton("Selesaikan Rental");
    pBtn.add(btnSimpan); pBtn.add(btnBatal); pBtn.add(btnSelesai);
    pInput.add(new JLabel()); pInput.add(pBtn);

    JPanel pSearch = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
    pSearch.add(new JLabel("Cari:")); txtSearch = new JTextField(15);
    btnCari = new JButton("Cari");
    pSearch.add(txtSearch); pSearch.add(btnCari);

    String[] cols = {"ID", "Customer", "Kendaraan", "Mulai", "Selesai", "Hari", "Total", "Status"};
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

    // Hitung estimasi total otomatis
    cmbVehicle.addActionListener(e -> hitungEstimasi());
    txtTotalDays.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyReleased(java.awt.event.KeyEvent e) { hitungEstimasi(); }
    });

    btnSimpan.addActionListener(e -> simpan());
    btnBatal.addActionListener(e -> clearForm());
    btnSelesai.addActionListener(e -> selesaikan());
    btnCari.addActionListener(e -> cari());
    btnPrev.addActionListener(e -> { if (currentPage > 1) { currentPage--; loadData(); } });
    btnNext.addActionListener(e -> {
        if (currentPage < controller.totalHalaman(PAGE_SIZE)) { currentPage++; loadData(); }
    });
}

private void hitungEstimasi() {
    Vehicle v = (Vehicle) cmbVehicle.getSelectedItem();
    if (v != null) {
        lblHarga.setText("Rp " + String.format("%,.0f", v.getPricePerDay()));
        try {
            int days = Integer.parseInt(txtTotalDays.getText().trim());
            double total = days * v.getPricePerDay();
            lblTotal.setText("Rp " + String.format("%,.0f", total));
        } catch (NumberFormatException ex) {
            lblTotal.setText("Rp 0");
        }
    }
}

private void loadData() {
    tableModel.setRowCount(0);
    List<Object[]> list = controller.rentalPerHalaman(currentPage, PAGE_SIZE);
    for (Object[] row : list) tableModel.addRow(row);
    int total = controller.totalHalaman(PAGE_SIZE);
    lblPage.setText("Hal " + currentPage + "/" + Math.max(1, total));
    btnPrev.setEnabled(currentPage > 1);
    btnNext.setEnabled(currentPage < total);
}

private void simpan() {
    Customer customer = (Customer) cmbCustomer.getSelectedItem();
    Vehicle vehicle = (Vehicle) cmbVehicle.getSelectedItem();
    String msg = controller.buatRental(customer, vehicle,
        txtStartDate.getText().trim(), txtEndDate.getText().trim(),
        txtTotalDays.getText().trim());
    JOptionPane.showMessageDialog(this, msg);
    clearForm(); loadData();
    // Refresh combobox kendaraan
    cmbVehicle.removeAllItems();
    for (Vehicle v : vehicleController.kendaraanTersedia()) cmbVehicle.addItem(v);
}

private void selesaikan() {
    int row = table.getSelectedRow();
    if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih rental yang akan diselesaikan!"); return; }
    int rentalID = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
    // Ambil vehicleID dari rental — untuk sekarang kita update status manual
    String msg = controller.selesaikanRental(rentalID, 0);
    JOptionPane.showMessageDialog(this, msg);
    loadData();
    cmbVehicle.removeAllItems();
    for (Vehicle v : vehicleController.kendaraanTersedia()) cmbVehicle.addItem(v);
}

private void cari() {
    tableModel.setRowCount(0);
    for (Object[] row : controller.cariRental(txtSearch.getText().trim())) tableModel.addRow(row);
}

private void clearForm() {
    txtStartDate.setText(""); txtEndDate.setText(""); txtTotalDays.setText("");
    lblHarga.setText("Rp 0"); lblTotal.setText("Rp 0");
    table.clearSelection();
}

}