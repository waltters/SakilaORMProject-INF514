package com.sakila.models;

import java.sql.Timestamp;

public final class Inventory extends Entity {
    private int inventoryId;
    private Film objFilm;
    private int storeId;

    public Inventory() { super(); }

    public Inventory(int inventoryId, Film objFilm, int storeId, Timestamp lastUpdate) {
        super(lastUpdate, true);
        this.inventoryId = inventoryId;
        this.objFilm = objFilm;
        this.storeId = storeId;
    }

    @Override
    public int getId() { return inventoryId; }

    public int getInventoryId() { return inventoryId; }
    public void setInventoryId(int inventoryId) { this.inventoryId = inventoryId; }
    public Film getObjFilm() { return objFilm; }
    public void setObjFilm(Film objFilm) { this.objFilm = objFilm; }
    public int getStoreId() { return storeId; }
    public void setStoreId(int storeId) { this.storeId = storeId; }
}
