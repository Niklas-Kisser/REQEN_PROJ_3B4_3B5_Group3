package org.example;

import java.util.ArrayList;
import java.util.List;

public class CustomerManager {

    private final List<Customer> customers = new ArrayList<>();
    private int nextCustomerID = 1;

    public boolean createCustomer(String name, String email) {
        return createCustomer(name, email, null);
    }

    public boolean createCustomer(String name, String email,
                                  String password) {
        if (isRegistered(email)) {
            return false;
        }

        Customer customer = new Customer(
                nextCustomerID, name, email, password);

        customers.add(customer);
        nextCustomerID++;

        return true;
    }

    public boolean isRegistered(String email) {
        return getCustomer(email) != null;
    }

    public Customer viewCustomer(String email) {
        return getCustomer(email);
    }

    public Customer getCustomer(String email) {
        for (Customer customer : customers) {
            if (customer.getEmail().equals(email)) {
                return customer;
            }
        }
        return null;
    }

    public int countCustomersByEmail(String email) {
        int count = 0;

        for (Customer customer : customers) {
            if (customer.getEmail().equals(email)) {
                count++;
            }
        }

        return count;
    }

    public List<Customer> getCustomers() {
        return new ArrayList<>(customers);
    }

    public boolean updateCustomer(String email, String newName, String newEmail) {
        Customer customer = getCustomer(email);

        if (customer == null) {
            return false;
        }

        if (!email.equals(newEmail) && isRegistered(newEmail)) {
            return false;
        }

        customer.setName(newName);
        customer.setEmail(newEmail);

        return true;
    }

    public boolean deleteCustomer(String email) {
        Customer customer = getCustomer(email);

        if (customer == null) {
            return false;
        }

        customers.remove(customer);

        return true;
    }

    public Customer login(String email, String password) {
        Customer customer = getCustomer(email);

        if (customer == null || !customer.matchesPassword(password)) {
            return null;
        }

        return customer;
    }
}