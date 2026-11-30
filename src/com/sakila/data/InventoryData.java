package com.sakila.data;

import com.sakila.models.Film;
import com.sakila.models.Inventory;
import java.sql.*;

public final class InventoryData extends DataContext<Inventory> {

    private final FilmData filmData;

    public InventoryData(Connection connection) {
        super(connection, "inventory", "inventory_id");
        this.filmData = new FilmData(connection);
    }

    @Override
    protected Inventory mapResultSetToEntity(ResultSet rs) throws SQLException {
        Film film = filmData.get(rs.getInt("film_id"));
        return new Inventory(
            rs.getInt("inventory_id"),
            film,
            rs.getInt("store_id"),
            rs.getTimestamp("last_update")
        );
    }

    @Override
    protected String buildInsertSQL() {
        return "INSERT INTO inventory (film_id, store_id) VALUES (?, ?)";
    }

    @Override
    protected String buildUpdateSQL() {
        return "UPDATE inventory SET film_id = ?, store_id = ? WHERE inventory_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Inventory entity) throws SQLException {
        ps.setInt(1, entity.getObjFilm().getFilmId());
        ps.setInt(2, entity.getStoreId());
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, Inventory entity) throws SQLException {
        ps.setInt(1, entity.getObjFilm().getFilmId());
        ps.setInt(2, entity.getStoreId());
        ps.setInt(3, entity.getInventoryId());
    }

    @Override
    protected void setGeneratedId(Inventory entity, int id) {
        entity.setInventoryId(id);
    }
}
