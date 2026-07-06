package dao;

import model.Payment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDao {
private Connection connection;

public PaymentDao() {
    this.connection = DBConnection.getConnection();
}

public int create(Payment p) {
    String sql = "INSERT INTO payments (rentalID, amount, paymentMethod, status) VALUES (?,?,?,?)";
    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, p.getRentalID());
        ps.setDouble(2, p.getAmount());
        ps.setString(3, p.getPaymentMethod());
        ps.setString(4, p.getStatus());
        ps.executeUpdate();
        return 1;
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
        return 0;
    }
}

public List<Object[]> getAll() {
    List<Object[]> list = new ArrayList<>();
    String sql = "SELECT p.paymentID, p.rentalID, c.name, p.amount, p.paymentMethod, p.status, p.paymentDate " +
                 "FROM payments p JOIN rentals r ON p.rentalID=r.rentalID " +
                 "JOIN customers c ON r.customerID=c.customerID";
    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Object[]{
                rs.getInt("paymentID"),
                rs.getInt("rentalID"),
                rs.getString("name"),
                rs.getDouble("amount"),
                rs.getString("paymentMethod"),
                rs.getString("status"),
                rs.getString("paymentDate")
            });
        }
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
    return list;
}

public List<Object[]> getPaged(int offset, int limit) {
    List<Object[]> list = new ArrayList<>();
    String sql = "SELECT p.paymentID, p.rentalID, c.name, p.amount, p.paymentMethod, p.status, p.paymentDate " +
                 "FROM payments p JOIN rentals r ON p.rentalID=r.rentalID " +
                 "JOIN customers c ON r.customerID=c.customerID LIMIT ? OFFSET ?";
    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, limit);
        ps.setInt(2, offset);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Object[]{
                rs.getInt("paymentID"),
                rs.getInt("rentalID"),
                rs.getString("name"),
                rs.getDouble("amount"),
                rs.getString("paymentMethod"),
                rs.getString("status"),
                rs.getString("paymentDate")
            });
        }
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
    return list;
}

public int count() {
    try {
        ResultSet rs = connection.prepareStatement(
            "SELECT COUNT(*) FROM payments").executeQuery();
        if (rs.next()) return rs.getInt(1);
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
    return 0;
}

}