package com.sakila.data;

import com.sakila.models.Country;
import java.sql.*;

public final class CountryData extends DataContext<Country> {

    public CountryData(Connection connection) {
        super(connection, "country", "country_id");
    }

    @Override
    protected Country mapResultSetToEntity(ResultSet rs) throws SQLException {
        return new Country(
            rs.getInt("country_id"),
            rs.getString("country"),
            rs.getTimestamp("last_update")
        );
    }

    @Override
    protected String buildInsertSQL() {
        return "INSERT INTO country (country) VALUES (?)";
    }

    @Override
    protected String buildUpdateSQL() {
        return "UPDATE country SET country = ? WHERE country_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Country entity) throws SQLException {
        ps.setString(1, entity.getCountry());
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, Country entity) throws SQLException {
        ps.setString(1, entity.getCountry());
        ps.setInt(2, entity.getCountryId());
    }

    @Override
    protected void setGeneratedId(Country entity, int id) {
        entity.setCountryId(id);
    }
}
