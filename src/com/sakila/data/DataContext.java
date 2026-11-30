package com.sakila.data;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public abstract class DataContext<T> implements iDatapost<T> {

    protected Connection connection;
    protected String tableName;
    protected String primaryKeyColumn;

    public DataContext(Connection connection, String tableName, String primaryKeyColumn) {
        this.connection = connection;
        this.tableName = tableName;
        this.primaryKeyColumn = primaryKeyColumn;
    }

    protected abstract T mapResultSetToEntity(ResultSet rs) throws SQLException;
    protected abstract String buildInsertSQL();
    protected abstract String buildUpdateSQL();
    protected abstract void setInsertParameters(PreparedStatement ps, T entity) throws SQLException;
    protected abstract void setUpdateParameters(PreparedStatement ps, T entity) throws SQLException;
    protected abstract void setGeneratedId(T entity, int id);

    protected boolean hasActiveColumn() {
        return false;
    }

    @Override
    public final boolean post(T entity) {
        try (PreparedStatement ps = connection.prepareStatement(buildInsertSQL(), Statement.RETURN_GENERATED_KEYS)) {
            setInsertParameters(ps, entity);
            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        setGeneratedId(entity, generatedKeys.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error en POST (" + tableName + "): " + e.getMessage());
        }
        return false;
    }

    @Override
    public final boolean put(T entity) {
        try (PreparedStatement ps = connection.prepareStatement(buildUpdateSQL())) {
            setUpdateParameters(ps, entity);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error en PUT (" + tableName + "): " + e.getMessage());
        }
        return false;
    }

    @Override
    public final boolean delete(int id) {
        String sql = hasActiveColumn()
                ? "UPDATE " + tableName + " SET active = 0 WHERE " + primaryKeyColumn + " = ?"
                : "DELETE FROM " + tableName + " WHERE " + primaryKeyColumn + " = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error en DELETE (" + tableName + "): " + e.getMessage());
        }
        return false;
    }

    @Override
    public final T get(int id) {
        String sql = "SELECT * FROM " + tableName + " WHERE " + primaryKeyColumn + " = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToEntity(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en GET por ID (" + tableName + "): " + e.getMessage());
        }
        return null;
    }

    @Override
    public final List<T> get() {
        List<T> list = new ArrayList<>();
        String sql = "SELECT * FROM " + tableName;
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapResultSetToEntity(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error en GET ALL (" + tableName + "): " + e.getMessage());
        }
        return list;
    }

    @Override
    public final List<T> get(String filterColumn, Object value) {
        List<T> list = new ArrayList<>();
        String sql = "SELECT * FROM " + tableName + " WHERE " + filterColumn + " LIKE ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, "%" + value + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToEntity(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en GET filtrado (" + tableName + "): " + e.getMessage());
        }
        return list;
    }
}
