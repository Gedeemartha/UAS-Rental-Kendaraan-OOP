package model;

public class Customer extends Person {
    private int customerID;
    private String address;

    public Customer(int customerID, String idCard, String name, String phone, String address) {
        super(idCard, name, phone);
        this.customerID = customerID;
        this.address = address;
    }

    public Customer(String idCard, String name, String phone, String address) {
        super(idCard, name, phone);
        this.address = address;
    }

    @Override
    public String getInfo() {
        return "Customer: " + name + " | Phone: " + phone;
    }

    public int getCustomerID() { return customerID; }
    public String getAddress() { return address; }

    @Override
    public String toString() { return this.name; }
}