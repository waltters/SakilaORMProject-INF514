package com.sakila.models;

import java.sql.Timestamp;

public abstract class Entity {
    protected Timestamp lastUpdate;
    protected boolean active;

    public Entity() {
        this.active = true;
        this.lastUpdate = new Timestamp(System.currentTimeMillis());
    }

    public Entity(Timestamp lastUpdate, boolean active) {
        this.lastUpdate = lastUpdate;
        this.active = active;
    }

    public abstract int getId();

    public Timestamp getLastUpdate() { return lastUpdate; }
    public void setLastUpdate(Timestamp lastUpdate) { this.lastUpdate = lastUpdate; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
