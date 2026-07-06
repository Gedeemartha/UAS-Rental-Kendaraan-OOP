package view;

import javax.swing.*;

public class Dashboard extends JFrame {

public Dashboard() {
    setTitle("Sistem Rental Kendaraan");
    setSize(500, 400);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    buildMenu();
}

private void buildMenu() {
    JMenuBar menuBar = new JMenuBar();

    JMenu menuFile = new JMenu("File");
    JMenuItem menuKeluar = new JMenuItem("Keluar");
    menuKeluar.addActionListener(e -> System.exit(0));
    menuFile.add(menuKeluar);

    JMenu menuData = new JMenu("Data");

    JMenuItem menuCustomer = new JMenuItem("Customer");
    menuCustomer.addActionListener(e -> new CustomerForm().setVisible(true));

    JMenuItem menuKendaraan = new JMenuItem("Kendaraan");
    menuKendaraan.addActionListener(e -> new VehicleForm().setVisible(true));

    JMenuItem menuRental = new JMenuItem("Rental");
    menuRental.addActionListener(e -> new RentalForm().setVisible(true));

    JMenuItem menuPayment = new JMenuItem("Pembayaran");
    menuPayment.addActionListener(e -> new PaymentForm().setVisible(true));

    menuData.add(menuCustomer);
    menuData.add(menuKendaraan);
    menuData.add(menuRental);
    menuData.add(menuPayment);

    menuBar.add(menuFile);
    menuBar.add(menuData);
    setJMenuBar(menuBar);

    // Panel tengah
    JPanel panel = new JPanel(new java.awt.BorderLayout());
    JLabel lblTitle = new JLabel("SISTEM RENTAL KENDARAAN", JLabel.CENTER);
    lblTitle.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 20));
    JLabel lblSub = new JLabel("Pilih menu di atas untuk mulai", JLabel.CENTER);
    panel.add(lblTitle, java.awt.BorderLayout.CENTER);
    panel.add(lblSub, java.awt.BorderLayout.SOUTH);
    add(panel);
}

public static void main(String[] args) {
    java.awt.EventQueue.invokeLater(() -> new Dashboard().setVisible(true));
}

}