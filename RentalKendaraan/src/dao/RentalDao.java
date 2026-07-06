package dao;

import model.Rental;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RentalDao {
private Connection connection;

public RentalDao() {
    this.connection = DBConnection.getConnection();
}

public int create(Rental r) {
    String sql = "INSERT INTO rentals (customerID, vehicleID, startDate, endDate, totalDays, totalPrice, status) VALUES (?,?,?,?,?,?,?)";
    try {
        PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setInt(1, r.getCustomerID());
        ps.setInt(2, r.getVehicleID());
        ps.setString(3, r.getStartDate());
        ps.setString(4, r.getEndDate());
        ps.setInt(5, r.getTotalDays());
        ps.setDouble(6, r.getTotalPrice());
        ps.setString(7, r.getStatus());
        ps.executeUpdate();
        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) r.setRentalID(rs.getInt(1));
        return 1;
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
        return 0;
    }
}

public List<Object[]> getAll() {
    List<Object[]> list = new ArrayList<>();
    String sql = "SELECT r.rentalID, c.name, v.brand, v.plateNumber, r.startDate, r.endDate, r.totalDays, r.totalPrice, r.status " +
                 "FROM rentals r JOIN customers c ON r.customerID=c.customerID " +
                 "JOIN vehicles v ON r.vehicleID=v.vehicleID";
    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Object[]{
                rs.getInt("rentalID"),
                rs.getString("name"),
                rs.getString("brand") + " - " + rs.getString("plateNumber"),
                rs.getString("startDate"),
                rs.getString("endDate"),
                rs.getInt("totalDays"),
                rs.getDouble("totalPrice"),
                rs.getString("status")
            });
        }
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
    return list;
}

public List<Object[]> search(String keyword) {
    List<Object[]> list = new ArrayList<>();
    String sql = "SELECT r.rentalID, c.name, v.brand, v.plateNumber, r.startDate, r.endDate, r.totalDays, r.totalPrice, r.status " +
                 "FROM rentals r JOIN customers c ON r.customerID=c.customerID " +
                 "JOIN vehicles v ON r.vehicleID=v.vehicleID " +
                 "WHERE c.name LIKE ? OR v.brand LIKE ?";
    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Object[]{
                rs.getInt("rentalID"),
                rs.getString("name"),
                rs.getString("brand") + " - " + rs.getString("plateNumber"),
                rs.getString("startDate"),
                rs.getString("endDate"),
                rs.getInt("totalDays"),
                rs.getDouble("totalPrice"),
                rs.getString("status")
            });
        }
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
    return list;
}

public List<Object[]> getPaged(int offset, int limit) {
    List<Object[]> list = new ArrayList<>();
    String sql = "SELECT r.rentalID, c.name, v.brand, v.plateNumber, r.startDate, r.endDate, r.totalDays, r.totalPrice, r.status " +
                 "FROM rentals r JOIN customers c ON r.customerID=c.customerID " +
                 "JOIN vehicles v ON r.vehicleID=v.vehicleID LIMIT ? OFFSET ?";
    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, limit);
        ps.setInt(2, offset);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Object[]{
                rs.getInt("rentalID"),
                rs.getString("name"),
                rs.getString("brand") + " - " + rs.getString("plateNumber"),
                rs.getString("startDate"),
                rs.getString("endDate"),
                rs.getInt("totalDays"),
                rs.getDouble("totalPrice"),
                rs.getString("status")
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
            "SELECT COUNT(*) FROM rentals").executeQuery();
        if (rs.next()) return rs.getInt(1);
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
    return 0;
}

public int updateStatus(int rentalID, String status) {
    String sql = "UPDATE rentals SET status=? WHERE rentalID=?";
    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, status);
        ps.setInt(2, rentalID);
        ps.executeUpdate();
        return 1;
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
        return 0;
    }
}

}