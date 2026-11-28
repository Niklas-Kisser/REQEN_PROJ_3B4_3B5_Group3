package org.example;

public class Customer {

    private final int customerID;
    private String name;
    private String email;
    private final CustomerAccount customerAccount;

    public Customer(int customerID, String name, String email) {
        this.customerID = customerID;
        this.name = name;
        this.email = email;
        this.customerAccount = new CustomerAccount(customerID);
    }

    public int getCustomerID() {
        return customerID;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public CustomerAccount getCustomerAccount() {
        return customerAccount;
    }
}