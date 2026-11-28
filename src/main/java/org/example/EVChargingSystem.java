package org.example;

public class EVChargingSystem {

    public static void main(String[] args) {

        CustomerManager customerManager = new CustomerManager();

        // C-1.1a: Register
        System.out.println("Customer Registration");

        customerManager.createCustomer(
                "Anna Miller", "anna@example.com");

        System.out.println("Customer registered: "
                + customerManager.isRegistered("anna@example.com"));

        Customer customer = customerManager.getCustomer("anna@example.com");

        System.out.println("Customer Account created: "
                + (customer.getCustomerAccount() != null));

        // Duplicate registration
        customerManager.createCustomer(
                "Anna Miller", "anna@example.com");

        System.out.println("Number of customers with this email: "
                + customerManager.countCustomersByEmail("anna@example.com"));
    }
}