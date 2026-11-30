package com.sakila.models;

import java.sql.Timestamp;

public final class Payment extends Entity {
    private int paymentId;
    private Customer objCustomer;
    private int staffId;
    private Rental objRental;
    private double amount;
    private Timestamp paymentDate;

    public Payment() { super(); }

    public Payment(int paymentId, Customer objCustomer, int staffId, Rental objRental,
                   double amount, Timestamp paymentDate, Timestamp lastUpdate) {
        super(lastUpdate, true);
        this.paymentId = paymentId;
        this.objCustomer = objCustomer;
        this.staffId = staffId;
        this.objRental = objRental;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    @Override
    public int getId() { return paymentId; }

    public int getPaymentId() { return paymentId; }
    public void setPaymentId(int paymentId) { this.paymentId = paymentId; }
    public Customer getObjCustomer() { return objCustomer; }
    public void setObjCustomer(Customer objCustomer) { this.objCustomer = objCustomer; }
    public int getStaffId() { return staffId; }
    public void setStaffId(int staffId) { this.staffId = staffId; }
    public Rental getObjRental() { return objRental; }
    public void setObjRental(Rental objRental) { this.objRental = objRental; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public Timestamp getPaymentDate() { return paymentDate; }
    public void setPaymentDate(Timestamp paymentDate) { this.paymentDate = paymentDate; }
}
