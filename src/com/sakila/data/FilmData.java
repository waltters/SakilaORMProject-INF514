package com.sakila.data;

import com.sakila.models.Film;
import java.sql.*;

public final class FilmData extends DataContext<Film> {

    public FilmData(Connection connection) {
        super(connection, "film", "film_id");
    }

    @Override
    protected Film mapResultSetToEntity(ResultSet rs) throws SQLException {
        return new Film(
            rs.getInt("film_id"),
            rs.getString("title"),
            rs.getString("description"),
            rs.getInt("release_year"),
            rs.getInt("language_id"),
            rs.getInt("rental_duration"),
            rs.getDouble("rental_rate"),
            rs.getInt("length"),
            rs.getDouble("replacement_cost"),
            rs.getString("rating"),
            rs.getTimestamp("last_update")
        );
    }

    @Override
    protected String buildInsertSQL() {
        return "INSERT INTO film (title, description, release_year, language_id, rental_duration, rental_rate, length, replacement_cost, rating) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override
    protected String buildUpdateSQL() {
        return "UPDATE film SET title = ?, description = ?, release_year = ?, language_id = ?, rental_duration = ?, rental_rate = ?, length = ?, replacement_cost = ?, rating = ? WHERE film_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Film entity) throws SQLException {
        ps.setString(1, entity.getTitle());
        ps.setString(2, entity.getDescription());
        ps.setInt(3, entity.getReleaseYear());
        ps.setInt(4, entity.getLanguageId());
        ps.setInt(5, entity.getRentalDuration());
        ps.setDouble(6, entity.getRentalRate());
        ps.setInt(7, entity.getLength());
        ps.setDouble(8, entity.getReplacementCost());
        ps.setString(9, entity.getRating());
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, Film entity) throws SQLException {
        setInsertParameters(ps, entity);
        ps.setInt(10, entity.getFilmId());
    }

    @Override
    protected void setGeneratedId(Film entity, int id) {
        entity.setFilmId(id);
    }
}
