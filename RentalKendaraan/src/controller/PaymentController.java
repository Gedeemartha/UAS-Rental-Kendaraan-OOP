package controller;

import dao.PaymentDao;
import dao.RentalDao;
import model.Payment;
import java.util.List;

public class PaymentController {
private PaymentDao paymentDao;
private RentalDao rentalDao;

public PaymentController() {
    this.paymentDao = new PaymentDao();
    this.rentalDao = new RentalDao();
}

public String bayar(int rentalID, String amountStr, String method) {
    if (amountStr.isEmpty() || method.isEmpty()) {
        return "GAGAL: Semua field wajib diisi!";
    }
    double amount;
    try {
        amount = Double.parseDouble(amountStr);
    } catch (NumberFormatException e) {
        return "GAGAL: Jumlah pembayaran harus angka!";
    }
    if (amount <= 0) return "GAGAL: Jumlah pembayaran harus lebih dari 0!";

    Payment p = new Payment(rentalID, amount, method, "Lunas");
    return paymentDao.create(p) == 1 ? "Pembayaran berhasil! Status: Lunas" : "GAGAL!";
}

public List<Object[]> semuaPayment() { return paymentDao.getAll(); }

public List<Object[]> paymentPerHalaman(int page, int pageSize) {
    return paymentDao.getPaged((page - 1) * pageSize, pageSize);
}

public int totalHalaman(int pageSize) {
    return (int) Math.ceil((double) paymentDao.count() / pageSize);
}

}