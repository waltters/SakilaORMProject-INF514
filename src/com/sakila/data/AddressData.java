package com.sakila.data;

import com.sakila.models.Address;
import com.sakila.models.City;
import java.sql.*;

public final class AddressData extends DataContext<Address> {

    private final CityData cityData;

    public AddressData(Connection connection) {
        super(connection, "address", "address_id");
        this.cityData = new CityData(connection);
    }

    @Override
    protected Address mapResultSetToEntity(ResultSet rs) throws SQLException {
        City city = cityData.get(rs.getInt("city_id"));
        return new Address(
            rs.getInt("address_id"),
            rs.getString("address"),
            rs.getString("district"),
            city,
            rs.getString("postal_code"),
            rs.getString("phone"),
            rs.getTimestamp("last_update")
        );
    }

    @Override
    protected String buildInsertSQL() {
        return "INSERT INTO address (address, district, city_id, postal_code, phone, location) VALUES (?, ?, ?, ?, ?, ST_GeomFromText('POINT(0 0)'))";
    }

    @Override
    protected String buildUpdateSQL() {
        return "UPDATE address SET address = ?, district = ?, city_id = ?, postal_code = ?, phone = ? WHERE address_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Address entity) throws SQLException {
        ps.setString(1, entity.getAddress());
        ps.setString(2, entity.getDistrict());
        ps.setInt(3, entity.getObjCity().getCityId());
        ps.setString(4, entity.getPostalCode());
        ps.setString(5, entity.getPhone());
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, Address entity) throws SQLException {
        ps.setString(1, entity.getAddress());
        ps.setString(2, entity.getDistrict());
        ps.setInt(3, entity.getObjCity().getCityId());
        ps.setString(4, entity.getPostalCode());
        ps.setString(5, entity.getPhone());
        ps.setInt(6, entity.getAddressId());
    }

    @Override
    protected void setGeneratedId(Address entity, int id) {
        entity.setAddressId(id);
    }
}
