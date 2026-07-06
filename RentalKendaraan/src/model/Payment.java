package model;

public class Payment {
    private int paymentID;
    private int rentalID;
    private double amount;
    private String paymentMethod;
    private String status;

    public Payment(int rentalID, double amount, String paymentMethod, String status) {
        this.rentalID = rentalID;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }

    public int getPaymentID() { return paymentID; }
    public void setPaymentID(int paymentID) { this.paymentID = paymentID; }
    public int getRentalID() { return rentalID; }
    public double getAmount() { return amount; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getStatus() { return status; }
}