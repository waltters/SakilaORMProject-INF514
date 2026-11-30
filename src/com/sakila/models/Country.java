package com.sakila.models;

import java.sql.Timestamp;

public final class Country extends Entity {
    private int countryId;
    private String country;

    public Country() { super(); }

    public Country(int countryId, String country, Timestamp lastUpdate) {
        super(lastUpdate, true);
        this.countryId = countryId;
        this.country = country;
    }

    @Override
    public int getId() { return countryId; }

    public int getCountryId() { return countryId; }
    public void setCountryId(int countryId) { this.countryId = countryId; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    @Override
    public String toString() {
        return countryId + " - " + country;
    }
}
