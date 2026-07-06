package view;

import controller.PaymentController;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class PaymentForm extends JFrame {

private PaymentController controller = new PaymentController();
private DefaultTableModel tableModel;
private int currentPage = 1;
private final int PAGE_SIZE = 5;

private JTextField txtRentalID, txtAmount;
private JComboBox<String> cmbMethod;
private JButton btnBayar, btnBatal, btnPrev, btnNext;
private JTable table;
private JLabel lblPage;

public PaymentForm() {
    setTitle("Pembayaran Rental");
    setSize(800, 500);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    buildUI();
    loadData();
}

private void buildUI() {
    JPanel pInput = new JPanel(new java.awt.GridLayout(4, 2, 5, 5));
    pInput.setBorder(BorderFactory.createTitledBorder("Input Pembayaran"));

    pInput.add(new JLabel("ID Rental:")); txtRentalID = new JTextField(); pInput.add(txtRentalID);
    pInput.add(new JLabel("Jumlah Bayar (Rp):")); txtAmount = new JTextField(); pInput.add(txtAmount);
    pInput.add(new JLabel("Metode:"));
    cmbMethod = new JComboBox<>(new String[]{"Cash", "Transfer Bank", "QRIS"});
    pInput.add(cmbMethod);

    JPanel pBtn = new JPanel(new java.awt.FlowLayout());
    btnBayar = new JButton("Bayar"); btnBatal = new JButton("Batal");
    pBtn.add(btnBayar); pBtn.add(btnBatal);
    pInput.add(new JLabel()); pInput.add(pBtn);

    String[] cols = {"ID", "Rental ID", "Customer", "Jumlah", "Metode", "Status", "Tanggal"};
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
    pCenter.add(new JScrollPane(table), java.awt.BorderLayout.CENTER);
    pCenter.add(pPage, java.awt.BorderLayout.SOUTH);
    add(pCenter, java.awt.BorderLayout.CENTER);

    btnBayar.addActionListener(e -> bayar());
    btnBatal.addActionListener(e -> clearForm());
    btnPrev.addActionListener(e -> { if (currentPage > 1) { currentPage--; loadData(); } });
    btnNext.addActionListener(e -> {
        if (currentPage < controller.totalHalaman(PAGE_SIZE)) { currentPage++; loadData(); }
    });

    table.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent e) {
            int row = table.getSelectedRow();
            if (row >= 0) {
                txtRentalID.setText(tableModel.getValueAt(row, 1).toString());
                txtAmount.setText(tableModel.getValueAt(row, 3).toString());
            }
        }
    });
}

private void loadData() {
    tableModel.setRowCount(0);
    List<Object[]> list = controller.paymentPerHalaman(currentPage, PAGE_SIZE);
    for (Object[] row : list) tableModel.addRow(row);
    int total = controller.totalHalaman(PAGE_SIZE);
    lblPage.setText("Hal " + currentPage + "/" + Math.max(1, total));
    btnPrev.setEnabled(currentPage > 1);
    btnNext.setEnabled(currentPage < total);
}

private void bayar() {
    if (txtRentalID.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Masukkan ID Rental!");
        return;
    }
    try {
        int rentalID = Integer.parseInt(txtRentalID.getText().trim());
        String msg = controller.bayar(rentalID, txtAmount.getText().trim(),
            cmbMethod.getSelectedItem().toString());
        JOptionPane.showMessageDialog(this, msg);
        clearForm(); loadData();
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "ID Rental harus angka!");
    }
}

private void clearForm() {
    txtRentalID.setText(""); txtAmount.setText("");
    cmbMethod.setSelectedIndex(0); table.clearSelection();
}

}