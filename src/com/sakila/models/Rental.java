package com.sakila.models;

import java.sql.Timestamp;

public final class Rental extends Entity {
    private int rentalId;
    private Timestamp rentalDate;
    private Inventory objInventory;
    private Customer objCustomer;
    private Timestamp returnDate;
    private int staffId;

    public Rental() { super(); }

    public Rental(int rentalId, Timestamp rentalDate, Inventory objInventory,
                  Customer objCustomer, Timestamp returnDate, int staffId, Timestamp lastUpdate) {
        super(lastUpdate, true);
        this.rentalId = rentalId;
        this.rentalDate = rentalDate;
        this.objInventory = objInventory;
        this.objCustomer = objCustomer;
        this.returnDate = returnDate;
        this.staffId = staffId;
    }

    @Override
    public int getId() { return rentalId; }

    public int getRentalId() { return rentalId; }
    public void setRentalId(int rentalId) { this.rentalId = rentalId; }
    public Timestamp getRentalDate() { return rentalDate; }
    public void setRentalDate(Timestamp rentalDate) { this.rentalDate = rentalDate; }
    public Inventory getObjInventory() { return objInventory; }
    public void setObjInventory(Inventory objInventory) { this.objInventory = objInventory; }
    public Customer getObjCustomer() { return objCustomer; }
    public void setObjCustomer(Customer objCustomer) { this.objCustomer = objCustomer; }
    public Timestamp getReturnDate() { return returnDate; }
    public void setReturnDate(Timestamp returnDate) { this.returnDate = returnDate; }
    public int getStaffId() { return staffId; }
    public void setStaffId(int staffId) { this.staffId = staffId; }
}
