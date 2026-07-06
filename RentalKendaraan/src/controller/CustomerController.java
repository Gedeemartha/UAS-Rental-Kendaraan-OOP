package controller;

import dao.CustomerDao;
import model.Customer;
import java.util.List;

public class CustomerController {
private CustomerDao dao;

public CustomerController() {
    this.dao = new CustomerDao();
}

public String tambahCustomer(String idCard, String name, String phone, String address) {
    if (idCard.isEmpty() || name.isEmpty() || phone.isEmpty() || address.isEmpty()) {
        return "GAGAL: Semua field wajib diisi!";
    }
    if (!phone.matches("\\d+")) {
        return "GAGAL: Nomor telepon harus berupa angka!";
    }
    Customer c = new Customer(idCard, name, phone, address);
    return dao.create(c) == 1 ? "Customer berhasil ditambahkan!" : "GAGAL!";
}

public List<Customer> semuaCustomer() { return dao.getAll(); }

public List<Customer> cariCustomer(String keyword) {
    return keyword.isEmpty() ? dao.getAll() : dao.search(keyword);
}

public List<Customer> customerPerHalaman(int page, int pageSize) {
    return dao.getPaged((page - 1) * pageSize, pageSize);
}

public int totalHalaman(int pageSize) {
    return (int) Math.ceil((double) dao.count() / pageSize);
}

public String hapusCustomer(int customerID) {
    return dao.delete(customerID) == 1 ? "Customer dihapus!" : "GAGAL!";
}

}