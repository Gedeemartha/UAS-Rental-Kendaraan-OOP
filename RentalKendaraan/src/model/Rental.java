package model;

public class Rental {
    private int rentalID;
    private int customerID;
    private int vehicleID;
    private String startDate;
    private String endDate;
    private int totalDays;
    private double totalPrice;
    private String status;
    private String customerName;
    private String vehicleName;

    public Rental(int customerID, int vehicleID, String startDate,
                  String endDate, int totalDays, double totalPrice) {
        this.customerID = customerID;
        this.vehicleID = vehicleID;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalDays = totalDays;
        this.totalPrice = totalPrice;
        this.status = "Aktif";
    }

    public int getRentalID() { return rentalID; }
    public void setRentalID(int rentalID) { this.rentalID = rentalID; }
    public int getCustomerID() { return customerID; }
    public int getVehicleID() { return vehicleID; }
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
    public int getTotalDays() { return totalDays; }
    public double getTotalPrice() { return totalPrice; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getVehicleName() { return vehicleName; }
    public void setVehicleName(String vehicleName) { this.vehicleName = vehicleName; }
}