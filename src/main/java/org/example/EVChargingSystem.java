package org.example;

public class EVChargingSystem {

    public static void main(String[] args) {

        CustomerManager customerManager = new CustomerManager();

        // C-1.1a: Register
        System.out.println("Customer Registration");

        customerManager.createCustomer(
                "Anna Miller", "anna@example.com", "Test123!");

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

        // C-1.1a: Registration of multiple customers
        System.out.println("\nRegistration of multiple customers");

        customerManager.createCustomer(
                "Emir Yılmaz", "emir@example.com", "Test123!");

        customerManager.createCustomer(
                "Alex Rossi", "alex@example.com", "Test123!");

        customerManager.createCustomer(
                "Amara Okafor", "amara@example.com", "Test123!");

        customerManager.createCustomer(
                "Linh Nguyễn", "linh@example.com", "Test123!");

        System.out.println("Number of registered Customers: "
                + customerManager.getCustomers().size());

        for (Customer registeredCustomer : customerManager.getCustomers()) {
            System.out.println(
                    registeredCustomer.getName()
                            + " | " + registeredCustomer.getEmail()
                            + " | Account ID: "
                            + registeredCustomer.getCustomerAccount().getAccountID());
        }

        // C-1.1d: Edit Account Data
        System.out.println("\nEdit Account Data");

        boolean updated = customerManager.updateCustomer(
                "anna@example.com",
                "Anna Novak",
                "anna.novak@example.com");

        System.out.println("Account updated: " + updated);

        Customer updatedCustomer =
                customerManager.viewCustomer("anna.novak@example.com");

        System.out.println("Name: " + updatedCustomer.getName());
        System.out.println("Email: " + updatedCustomer.getEmail());
        System.out.println("Customer Account ID: "
                + updatedCustomer.getCustomerAccount().getAccountID());

        System.out.println("Duplicate email update accepted: "
                + customerManager.updateCustomer(
                "anna.novak@example.com",
                "Anna Novak",
                "alex@example.com"));

// C-1.1e: Delete Account
        System.out.println("\nDelete Account");

        System.out.println("Account deleted: "
                + customerManager.deleteCustomer("anna.novak@example.com"));

        System.out.println("Customer still registered: "
                + customerManager.isRegistered("anna.novak@example.com"));

        System.out.println("Remaining Customers: "
                + customerManager.getCustomers().size());

        System.out.println("Repeated deletion successful: "
                + customerManager.deleteCustomer("anna.novak@example.com"));

        // C-1.2a: Log in
        System.out.println("\nCustomer Login");

        Customer loggedInCustomer = customerManager.login(
                "emir@example.com", "Test123!");

        System.out.println("Login successful: "
                + (loggedInCustomer != null));

        if (loggedInCustomer != null) {
            System.out.println("Customer Account ID: "
                    + loggedInCustomer.getCustomerAccount().getAccountID());
        }

        System.out.println("Login with incorrect password: "
                + (customerManager.login(
                "emir@example.com", "Wrong123!") != null));

        System.out.println("Login with unknown email: "
                + (customerManager.login(
                "unknown@example.com", "Test123!") != null));
    }


}