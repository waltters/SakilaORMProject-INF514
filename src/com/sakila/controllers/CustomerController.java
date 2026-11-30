package com.sakila.controllers;

import com.sakila.data.AddressData;
import com.sakila.data.CustomerData;
import com.sakila.models.Address;
import com.sakila.models.Customer;
import com.sakila.utils.ValidatorUtil;
import java.sql.Connection;
import java.util.List;

public final class CustomerController {

    private final CustomerData customerData;
    private final AddressData addressData;

    public CustomerController(Connection connection) {
        this.customerData = new CustomerData(connection);
        this.addressData = new AddressData(connection);
    }

    public boolean createCustomer(int storeId, String firstName, String lastName, String email, int addressId) {
        if (!ValidatorUtil.isValidName(firstName) || !ValidatorUtil.isValidName(lastName)) {
            return false;
        }
        Address address = addressData.get(addressId);
        if (address == null) {
            return false;
        }
        Customer customer = new Customer();
        customer.setStoreId(storeId);
        customer.setFirstName(firstName.toUpperCase());
        customer.setLastName(lastName.toUpperCase());
        customer.setEmail(email);
        customer.setObjAddress(address);
        customer.setActive(true);
        return customerData.post(customer);
    }

    public boolean updateCustomer(int customerId, String firstName, String lastName, String email) {
        Customer existing = customerData.get(customerId);
        if (existing == null) {
            return false;
        }
        if (ValidatorUtil.isValidName(firstName)) existing.setFirstName(firstName.toUpperCase());
        if (ValidatorUtil.isValidName(lastName)) existing.setLastName(lastName.toUpperCase());
        if (email != null && !email.isBlank()) existing.setEmail(email);
        return customerData.put(existing);
    }

    public boolean deactivateCustomer(int customerId) {
        return customerData.delete(customerId);
    }

    public Customer findById(int id) {
        return customerData.get(id);
    }

    public List<Customer> getAllCustomers() {
        return customerData.get();
    }

    public List<Customer> searchByLastName(String lastName) {
        return customerData.get("last_name", lastName);
    }
}
