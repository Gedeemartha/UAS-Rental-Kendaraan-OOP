package view;

import controller.CustomerController;
import model.Customer;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class CustomerForm extends JFrame {

private CustomerController controller = new CustomerController();
private DefaultTableModel tableModel;
private int currentPage = 1;
private final int PAGE_SIZE = 5;

private JTextField txtIdCard, txtName, txtPhone, txtAddress, txtSearch;
private JButton btnSimpan, btnBatal, btnHapus, btnCari, btnPrev, btnNext;
private JTable table;
private JLabel lblPage;

public CustomerForm() {
    setTitle("Master Customer");
    setSize(700, 500);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    buildUI();
    loadData();
}

private void buildUI() {
    JPanel pInput = new JPanel(new java.awt.GridLayout(6, 2, 5, 5));
    pInput.setBorder(BorderFactory.createTitledBorder("Input Data Customer"));

    pInput.add(new JLabel("ID Card:")); txtIdCard = new JTextField(); pInput.add(txtIdCard);
    pInput.add(new JLabel("Nama:")); txtName = new JTextField(); pInput.add(txtName);
    pInput.add(new JLabel("No. Telepon:")); txtPhone = new JTextField(); pInput.add(txtPhone);
    pInput.add(new JLabel("Alamat:")); txtAddress = new JTextField(); pInput.add(txtAddress);

    JPanel pBtn = new JPanel(new java.awt.FlowLayout());
    btnSimpan = new JButton("Simpan"); btnBatal = new JButton("Batal"); btnHapus = new JButton("Hapus");
    pBtn.add(btnSimpan); pBtn.add(btnBatal); pBtn.add(btnHapus);
    pInput.add(new JLabel()); pInput.add(pBtn);

    JPanel pSearch = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
    pSearch.add(new JLabel("Cari:")); txtSearch = new JTextField(15);
    btnCari = new JButton("Cari");
    pSearch.add(txtSearch); pSearch.add(btnCari);

    String[] cols = {"ID", "ID Card", "Nama", "Telepon", "Alamat"};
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
                txtIdCard.setText(tableModel.getValueAt(row, 1).toString());
                txtName.setText(tableModel.getValueAt(row, 2).toString());
                txtPhone.setText(tableModel.getValueAt(row, 3).toString());
                txtAddress.setText(tableModel.getValueAt(row, 4).toString());
            }
        }
    });
}

private void loadData() {
    tableModel.setRowCount(0);
    List<Customer> list = controller.customerPerHalaman(currentPage, PAGE_SIZE);
    for (Customer c : list) {
        tableModel.addRow(new Object[]{
            c.getCustomerID(), c.getIdCard(), c.getName(), c.getPhone(), c.getAddress()
        });
    }
    int total = controller.totalHalaman(PAGE_SIZE);
    lblPage.setText("Hal " + currentPage + "/" + Math.max(1, total));
    btnPrev.setEnabled(currentPage > 1);
    btnNext.setEnabled(currentPage < total);
}

private void simpan() {
    String msg = controller.tambahCustomer(
        txtIdCard.getText().trim(), txtName.getText().trim(),
        txtPhone.getText().trim(), txtAddress.getText().trim()
    );
    JOptionPane.showMessageDialog(this, msg);
    clearForm(); loadData();
}

private void hapus() {
    int row = table.getSelectedRow();
    if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data dahulu!"); return; }
    int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
    int ok = JOptionPane.showConfirmDialog(this, "Hapus customer ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
    if (ok == JOptionPane.YES_OPTION) {
        JOptionPane.showMessageDialog(this, controller.hapusCustomer(id));
        loadData();
    }
}

private void cari() {
    tableModel.setRowCount(0);
    for (Customer c : controller.cariCustomer(txtSearch.getText().trim())) {
        tableModel.addRow(new Object[]{
            c.getCustomerID(), c.getIdCard(), c.getName(), c.getPhone(), c.getAddress()
        });
    }
}

private void clearForm() {
    txtIdCard.setText(""); txtName.setText(""); txtPhone.setText(""); txtAddress.setText("");
    table.clearSelection();
}

}