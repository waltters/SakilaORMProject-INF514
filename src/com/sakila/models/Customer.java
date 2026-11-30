package com.sakila.models;

import java.sql.Timestamp;

public final class Customer extends Entity {
    private int customerId;
    private int storeId;
    private String firstName;
    private String lastName;
    private String email;
    private Address objAddress;

    public Customer() { super(); }

    public Customer(int customerId, int storeId, String firstName, String lastName,
                    String email, Address objAddress, boolean active, Timestamp lastUpdate) {
        super(lastUpdate, active);
        this.customerId = customerId;
        this.storeId = storeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.objAddress = objAddress;
    }

    @Override
    public int getId() { return customerId; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public int getStoreId() { return storeId; }
    public void setStoreId(int storeId) { this.storeId = storeId; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Address getObjAddress() { return objAddress; }
    public void setObjAddress(Address objAddress) { this.objAddress = objAddress; }

    @Override
    public String toString() {
        return "[" + customerId + "] " + firstName + " " + lastName + " | Activo: " + (active ? "Si" : "No");
    }
}
