package controller;

import dao.VehicleDao;
import model.Vehicle;
import java.util.List;

public class VehicleController {
private VehicleDao dao;

public VehicleController() {
    this.dao = new VehicleDao();
}

public String tambahKendaraan(String plateNumber, String brand, String type, String priceStr) {
    if (plateNumber.isEmpty() || brand.isEmpty() || type.isEmpty() || priceStr.isEmpty()) {
        return "GAGAL: Semua field wajib diisi!";
    }
    double price;
    try {
        price = Double.parseDouble(priceStr);
    } catch (NumberFormatException e) {
        return "GAGAL: Harga harus berupa angka!";
    }
    if (price <= 0) return "GAGAL: Harga harus lebih dari 0!";

    Vehicle v = new Vehicle(plateNumber, brand, type, price);
    return dao.create(v) == 1 ? "Kendaraan berhasil ditambahkan!" : "GAGAL!";
}

public List<Vehicle> semuaKendaraan() { return dao.getAll(); }

public List<Vehicle> kendaraanTersedia() { return dao.getAvailable(); }

public List<Vehicle> cariKendaraan(String keyword) {
    return keyword.isEmpty() ? dao.getAll() : dao.search(keyword);
}

public List<Vehicle> kendaraanPerHalaman(int page, int pageSize) {
    return dao.getPaged((page - 1) * pageSize, pageSize);
}

public int totalHalaman(int pageSize) {
    return (int) Math.ceil((double) dao.count() / pageSize);
}

public String hapusKendaraan(int vehicleID) {
    return dao.delete(vehicleID) == 1 ? "Kendaraan dihapus!" : "GAGAL!";
}

}