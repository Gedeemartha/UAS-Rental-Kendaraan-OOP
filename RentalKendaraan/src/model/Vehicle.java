package model;

public class Vehicle {
    private int vehicleID;
    private String plateNumber;
    private String brand;
    private String type;
    private double pricePerDay;
    private String status;

    public Vehicle(int vehicleID, String plateNumber, String brand,
                   String type, double pricePerDay, String status) {
        this.vehicleID = vehicleID;
        this.plateNumber = plateNumber;
        this.brand = brand;
        this.type = type;
        this.pricePerDay = pricePerDay;
        this.status = status;
    }

    public Vehicle(String plateNumber, String brand, String type, double pricePerDay) {
        this.plateNumber = plateNumber;
        this.brand = brand;
        this.type = type;
        this.pricePerDay = pricePerDay;
        this.status = "Tersedia";
    }

    public int getVehicleID() { return vehicleID; }
    public String getPlateNumber() { return plateNumber; }
    public String getBrand() { return brand; }
    public String getType() { return type; }
    public double getPricePerDay() { return pricePerDay; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() { return brand + " - " + plateNumber; }
}