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

        // C-1.1b: Initial account balance
        System.out.println("Initial account balance: "
                + customer.getCustomerAccount().getBalance() + " EUR");

        // C-1.1a: Duplicate registration
        customerManager.createCustomer(
                "Anna Miller", "anna@example.com");

        System.out.println("Number of customers with this email: "
                + customerManager.countCustomersByEmail("anna@example.com"));

        // C-1.1c: View Account Data
        System.out.println("\nView Account Data");

        Customer viewedCustomer =
                customerManager.viewCustomer("anna@example.com");

        System.out.println("Name: " + viewedCustomer.getName());
        System.out.println("Email: " + viewedCustomer.getEmail());
        System.out.println("Customer Account ID: "
                + viewedCustomer.getCustomerAccount().getAccountID());
    }
}