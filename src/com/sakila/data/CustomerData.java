package com.sakila.data;

import com.sakila.models.Address;
import com.sakila.models.Customer;
import java.sql.*;

public final class CustomerData extends DataContext<Customer> {

    private final AddressData addressData;

    public CustomerData(Connection connection) {
        super(connection, "customer", "customer_id");
        this.addressData = new AddressData(connection);
    }

    @Override
    protected boolean hasActiveColumn() {
        return true;
    }

    @Override
    protected Customer mapResultSetToEntity(ResultSet rs) throws SQLException {
        Address address = addressData.get(rs.getInt("address_id"));
        return new Customer(
            rs.getInt("customer_id"),
            rs.getInt("store_id"),
            rs.getString("first_name"),
            rs.getString("last_name"),
            rs.getString("email"),
            address,
            rs.getBoolean("active"),
            rs.getTimestamp("last_update")
        );
    }

    @Override
    protected String buildInsertSQL() {
        return "INSERT INTO customer (store_id, first_name, last_name, email, address_id, active, create_date) VALUES (?, ?, ?, ?, ?, ?, NOW())";
    }

    @Override
    protected String buildUpdateSQL() {
        return "UPDATE customer SET store_id = ?, first_name = ?, last_name = ?, email = ?, address_id = ?, active = ? WHERE customer_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Customer entity) throws SQLException {
        ps.setInt(1, entity.getStoreId());
        ps.setString(2, entity.getFirstName());
        ps.setString(3, entity.getLastName());
        ps.setString(4, entity.getEmail());
        ps.setInt(5, entity.getObjAddress().getAddressId());
        ps.setBoolean(6, entity.isActive());
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, Customer entity) throws SQLException {
        ps.setInt(1, entity.getStoreId());
        ps.setString(2, entity.getFirstName());
        ps.setString(3, entity.getLastName());
        ps.setString(4, entity.getEmail());
        ps.setInt(5, entity.getObjAddress().getAddressId());
        ps.setBoolean(6, entity.isActive());
        ps.setInt(7, entity.getCustomerId());
    }

    @Override
    protected void setGeneratedId(Customer entity, int id) {
        entity.setCustomerId(id);
    }
}
