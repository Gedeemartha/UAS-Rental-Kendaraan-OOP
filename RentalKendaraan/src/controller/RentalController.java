package controller;

import dao.RentalDao;
import dao.VehicleDao;
import model.Customer;
import model.Rental;
import model.Vehicle;
import java.util.List;

public class RentalController {
private RentalDao rentalDao;
private VehicleDao vehicleDao;

public RentalController() {
    this.rentalDao = new RentalDao();
    this.vehicleDao = new VehicleDao();
}

public String buatRental(Customer customer, Vehicle vehicle,
                          String startDate, String endDate, String totalDaysStr) {
    if (customer == null || vehicle == null ||
        startDate.isEmpty() || endDate.isEmpty() || totalDaysStr.isEmpty()) {
        return "GAGAL: Semua field wajib diisi!";
    }
    if (!vehicle.getStatus().equals("Tersedia")) {
        return "GAGAL: Kendaraan sedang disewa!";
    }
    int totalDays;
    try {
        totalDays = Integer.parseInt(totalDaysStr);
    } catch (NumberFormatException e) {
        return "GAGAL: Jumlah hari harus angka!";
    }
    if (totalDays <= 0) return "GAGAL: Jumlah hari harus lebih dari 0!";

    double totalPrice = totalDays * vehicle.getPricePerDay();
    Rental rental = new Rental(customer.getCustomerID(), vehicle.getVehicleID(),
                               startDate, endDate, totalDays, totalPrice);
    int result = rentalDao.create(rental);
    if (result == 1) {
        vehicleDao.updateStatus(vehicle.getVehicleID(), "Disewa");
        return "Rental berhasil! Total: Rp " +
               String.format("%,.0f", totalPrice) + " (" + totalDays + " hari)";
    }
    return "GAGAL!";
}

public String selesaikanRental(int rentalID, int vehicleID) {
    int result = rentalDao.updateStatus(rentalID, "Selesai");
    if (result == 1) {
        vehicleDao.updateStatus(vehicleID, "Tersedia");
        return "Rental selesai! Kendaraan tersedia kembali.";
    }
    return "GAGAL!";
}

public List<Object[]> semuaRental() { return rentalDao.getAll(); }

public List<Object[]> cariRental(String keyword) {
    return keyword.isEmpty() ? rentalDao.getAll() : rentalDao.search(keyword);
}

public List<Object[]> rentalPerHalaman(int page, int pageSize) {
    return rentalDao.getPaged((page - 1) * pageSize, pageSize);
}

public int totalHalaman(int pageSize) {
    return (int) Math.ceil((double) rentalDao.count() / pageSize);
}

}