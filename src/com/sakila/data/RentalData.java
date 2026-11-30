package com.sakila.data;

import com.sakila.models.Customer;
import com.sakila.models.Inventory;
import com.sakila.models.Rental;
import java.sql.*;

public final class RentalData extends DataContext<Rental> {

    private final InventoryData inventoryData;
    private final CustomerData customerData;

    public RentalData(Connection connection) {
        super(connection, "rental", "rental_id");
        this.inventoryData = new InventoryData(connection);
        this.customerData = new CustomerData(connection);
    }

    @Override
    protected Rental mapResultSetToEntity(ResultSet rs) throws SQLException {
        Inventory inv = inventoryData.get(rs.getInt("inventory_id"));
        Customer cust = customerData.get(rs.getInt("customer_id"));
        return new Rental(
            rs.getInt("rental_id"),
            rs.getTimestamp("rental_date"),
            inv,
            cust,
            rs.getTimestamp("return_date"),
            rs.getInt("staff_id"),
            rs.getTimestamp("last_update")
        );
    }

    @Override
    protected String buildInsertSQL() {
        return "INSERT INTO rental (rental_date, inventory_id, customer_id, return_date, staff_id) VALUES (?, ?, ?, ?, ?)";
    }

    @Override
    protected String buildUpdateSQL() {
        return "UPDATE rental SET rental_date = ?, inventory_id = ?, customer_id = ?, return_date = ?, staff_id = ? WHERE rental_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Rental entity) throws SQLException {
        ps.setTimestamp(1, entity.getRentalDate());
        ps.setInt(2, entity.getObjInventory().getInventoryId());
        ps.setInt(3, entity.getObjCustomer().getCustomerId());
        ps.setTimestamp(4, entity.getReturnDate());
        ps.setInt(5, entity.getStaffId());
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, Rental entity) throws SQLException {
        setInsertParameters(ps, entity);
        ps.setInt(6, entity.getRentalId());
    }

    @Override
    protected void setGeneratedId(Rental entity, int id) {
        entity.setRentalId(id);
    }
}
