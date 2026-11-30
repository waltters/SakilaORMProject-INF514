package com.sakila.models;

import java.sql.Timestamp;

public final class Address extends Entity {
    private int addressId;
    private String address;
    private String district;
    private City objCity;
    private String postalCode;
    private String phone;

    public Address() { super(); }

    public Address(int addressId, String address, String district, City objCity, String postalCode, String phone, Timestamp lastUpdate) {
        super(lastUpdate, true);
        this.addressId = addressId;
        this.address = address;
        this.district = district;
        this.objCity = objCity;
        this.postalCode = postalCode;
        this.phone = phone;
    }

    @Override
    public int getId() { return addressId; }

    public int getAddressId() { return addressId; }
    public void setAddressId(int addressId) { this.addressId = addressId; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    public City getObjCity() { return objCity; }
    public void setObjCity(City objCity) { this.objCity = objCity; }
    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
