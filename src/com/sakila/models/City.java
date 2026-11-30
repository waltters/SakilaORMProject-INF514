package com.sakila.models;

import java.sql.Timestamp;

public final class City extends Entity {
    private int cityId;
    private String city;
    private Country objPais;

    public City() { super(); }

    public City(int cityId, String city, Country objPais, Timestamp lastUpdate) {
        super(lastUpdate, true);
        this.cityId = cityId;
        this.city = city;
        this.objPais = objPais;
    }

    @Override
    public int getId() { return cityId; }

    public int getCityId() { return cityId; }
    public void setCityId(int cityId) { this.cityId = cityId; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public Country getObjPais() { return objPais; }
    public void setObjPais(Country objPais) { this.objPais = objPais; }

    @Override
    public String toString() {
        return cityId + " - " + city + " (" + (objPais != null ? objPais.getCountry() : "N/A") + ")";
    }
}
