package com.sakila.controllers;

import com.sakila.data.CustomerData;
import com.sakila.data.InventoryData;
import com.sakila.data.PaymentData;
import com.sakila.data.RentalData;
import com.sakila.models.Customer;
import com.sakila.models.Inventory;
import com.sakila.models.Payment;
import com.sakila.models.Rental;
import java.sql.Connection;
import java.sql.Timestamp;
import java.util.List;

public final class RentalController {

    private final RentalData rentalData;
    private final InventoryData inventoryData;
    private final CustomerData customerData;
    private final PaymentData paymentData;

    public RentalController(Connection connection) {
        this.rentalData = new RentalData(connection);
        this.inventoryData = new InventoryData(connection);
        this.customerData = new CustomerData(connection);
        this.paymentData = new PaymentData(connection);
    }

    public boolean registerRental(int inventoryId, int customerId, int staffId, double amountPaid) {
        Inventory inventory = inventoryData.get(inventoryId);
        Customer customer = customerData.get(customerId);
        if (inventory == null || customer == null || !customer.isActive()) {
            return false;
        }
        Timestamp now = new Timestamp(System.currentTimeMillis());
        Rental rental = new Rental();
        rental.setRentalDate(now);
        rental.setObjInventory(inventory);
        rental.setObjCustomer(customer);
        rental.setStaffId(staffId);

        if (rentalData.post(rental)) {
            Payment payment = new Payment();
            payment.setObjCustomer(customer);
            payment.setStaffId(staffId);
            payment.setObjRental(rental);
            payment.setAmount(amountPaid);
            payment.setPaymentDate(now);
            return paymentData.post(payment);
        }
        return false;
    }

    public boolean registerReturn(int rentalId) {
        Rental rental = rentalData.get(rentalId);
        if (rental == null || rental.getReturnDate() != null) {
            return false;
        }
        rental.setReturnDate(new Timestamp(System.currentTimeMillis()));
        return rentalData.put(rental);
    }

    public List<Rental> getAllRentals() {
        return rentalData.get();
    }

    public List<Payment> getAllPayments() {
        return paymentData.get();
    }
}
