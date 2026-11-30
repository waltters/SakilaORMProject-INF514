package com.sakila.data;

import com.sakila.models.Customer;
import com.sakila.models.Payment;
import com.sakila.models.Rental;
import java.sql.*;

public final class PaymentData extends DataContext<Payment> {

    private final CustomerData customerData;
    private final RentalData rentalData;

    public PaymentData(Connection connection) {
        super(connection, "payment", "payment_id");
        this.customerData = new CustomerData(connection);
        this.rentalData = new RentalData(connection);
    }

    @Override
    protected Payment mapResultSetToEntity(ResultSet rs) throws SQLException {
        Customer cust = customerData.get(rs.getInt("customer_id"));
        int rentalId = rs.getInt("rental_id");
        Rental rental = rs.wasNull() ? null : rentalData.get(rentalId);
        return new Payment(
            rs.getInt("payment_id"),
            cust,
            rs.getInt("staff_id"),
            rental,
            rs.getDouble("amount"),
            rs.getTimestamp("payment_date"),
            rs.getTimestamp("last_update")
        );
    }

    @Override
    protected String buildInsertSQL() {
        return "INSERT INTO payment (customer_id, staff_id, rental_id, amount, payment_date) VALUES (?, ?, ?, ?, ?)";
    }

    @Override
    protected String buildUpdateSQL() {
        return "UPDATE payment SET customer_id = ?, staff_id = ?, rental_id = ?, amount = ?, payment_date = ? WHERE payment_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Payment entity) throws SQLException {
        ps.setInt(1, entity.getObjCustomer().getCustomerId());
        ps.setInt(2, entity.getStaffId());
        if (entity.getObjRental() != null) {
            ps.setInt(3, entity.getObjRental().getRentalId());
        } else {
            ps.setNull(3, Types.INTEGER);
        }
        ps.setDouble(4, entity.getAmount());
        ps.setTimestamp(5, entity.getPaymentDate());
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, Payment entity) throws SQLException {
        setInsertParameters(ps, entity);
        ps.setInt(6, entity.getPaymentId());
    }

    @Override
    protected void setGeneratedId(Payment entity, int id) {
        entity.setPaymentId(id);
    }
}
