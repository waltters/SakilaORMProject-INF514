package com.sakila.data;

import com.sakila.models.City;
import com.sakila.models.Country;
import java.sql.*;

public final class CityData extends DataContext<City> {

    private final CountryData countryData;

    public CityData(Connection connection) {
        super(connection, "city", "city_id");
        this.countryData = new CountryData(connection);
    }

    @Override
    protected City mapResultSetToEntity(ResultSet rs) throws SQLException {
        Country pais = countryData.get(rs.getInt("country_id"));
        return new City(
            rs.getInt("city_id"),
            rs.getString("city"),
            pais,
            rs.getTimestamp("last_update")
        );
    }

    @Override
    protected String buildInsertSQL() {
        return "INSERT INTO city (city, country_id) VALUES (?, ?)";
    }

    @Override
    protected String buildUpdateSQL() {
        return "UPDATE city SET city = ?, country_id = ? WHERE city_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, City entity) throws SQLException {
        ps.setString(1, entity.getCity());
        ps.setInt(2, entity.getObjPais().getCountryId());
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, City entity) throws SQLException {
        ps.setString(1, entity.getCity());
        ps.setInt(2, entity.getObjPais().getCountryId());
        ps.setInt(3, entity.getCityId());
    }

    @Override
    protected void setGeneratedId(City entity, int id) {
        entity.setCityId(id);
    }
}
