package dao;

import model.Vehicle;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleDao {
private Connection connection;

public VehicleDao() {
    this.connection = DBConnection.getConnection();
}

public int create(Vehicle v) {
    String sql = "INSERT INTO vehicles (plateNumber, brand, type, pricePerDay, status) VALUES (?,?,?,?,?)";
    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, v.getPlateNumber());
        ps.setString(2, v.getBrand());
        ps.setString(3, v.getType());
        ps.setDouble(4, v.getPricePerDay());
        ps.setString(5, "Tersedia");
        ps.executeUpdate();
        return 1;
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
        return 0;
    }
}

public List<Vehicle> getAll() {
    List<Vehicle> list = new ArrayList<>();
    String sql = "SELECT * FROM vehicles";
    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Vehicle(
                rs.getInt("vehicleID"),
                rs.getString("plateNumber"),
                rs.getString("brand"),
                rs.getString("type"),
                rs.getDouble("pricePerDay"),
                rs.getString("status")
            ));
        }
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
    return list;
}

public List<Vehicle> getAvailable() {
    List<Vehicle> list = new ArrayList<>();
    String sql = "SELECT * FROM vehicles WHERE status='Tersedia'";
    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Vehicle(
                rs.getInt("vehicleID"),
                rs.getString("plateNumber"),
                rs.getString("brand"),
                rs.getString("type"),
                rs.getDouble("pricePerDay"),
                rs.getString("status")
            ));
        }
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
    return list;
}

public List<Vehicle> search(String keyword) {
    List<Vehicle> list = new ArrayList<>();
    String sql = "SELECT * FROM vehicles WHERE brand LIKE ? OR plateNumber LIKE ? OR type LIKE ?";
    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");
        ps.setString(3, "%" + keyword + "%");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Vehicle(
                rs.getInt("vehicleID"),
                rs.getString("plateNumber"),
                rs.getString("brand"),
                rs.getString("type"),
                rs.getDouble("pricePerDay"),
                rs.getString("status")
            ));
        }
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
    return list;
}

public List<Vehicle> getPaged(int offset, int limit) {
    List<Vehicle> list = new ArrayList<>();
    String sql = "SELECT * FROM vehicles LIMIT ? OFFSET ?";
    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, limit);
        ps.setInt(2, offset);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Vehicle(
                rs.getInt("vehicleID"),
                rs.getString("plateNumber"),
                rs.getString("brand"),
                rs.getString("type"),
                rs.getDouble("pricePerDay"),
                rs.getString("status")
            ));
        }
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
    return list;
}

public int count() {
    try {
        ResultSet rs = connection.prepareStatement(
            "SELECT COUNT(*) FROM vehicles").executeQuery();
        if (rs.next()) return rs.getInt(1);
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
    return 0;
}

public int updateStatus(int vehicleID, String status) {
    String sql = "UPDATE vehicles SET status=? WHERE vehicleID=?";
    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, status);
        ps.setInt(2, vehicleID);
        ps.executeUpdate();
        return 1;
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
        return 0;
    }
}

public int delete(int vehicleID) {
    String sql = "DELETE FROM vehicles WHERE vehicleID=?";
    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, vehicleID);
        ps.executeUpdate();
        return 1;
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
        return 0;
    }
}

}