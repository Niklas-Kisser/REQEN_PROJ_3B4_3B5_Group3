package org.example;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import io.cucumber.datatable.DataTable;

import java.util.List;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

public class CustomerStepDefinitions {

    private final CustomerManager customerManager = new CustomerManager();

    private String name;
    private String email;
    private boolean registrationSuccessful;
    private Customer viewedCustomer;

    // C-1.1a: Register

    @Given("{string} with email {string} is not registered yet")
    public void customerIsNotRegisteredYet(String name, String email) {
        this.name = name;
        this.email = email;

        assertThat(customerManager.isRegistered(email)).isFalse();
    }

    @Given("{string} with email {string} is already registered")
    public void customerIsAlreadyRegistered(String name, String email) {
        this.name = name;
        this.email = email;

        assertThat(customerManager.createCustomer(name, email)).isTrue();
    }

    @When("the customer registers with the name {string} and the email {string}")
    public void customerRegisters(String name, String email) {
        this.name = name;
        this.email = email;

        registrationSuccessful = customerManager.createCustomer(name, email);
    }

    @Then("the customer is registered as a Customer")
    public void customerIsRegistered() {
        assertThat(registrationSuccessful).isTrue();
        assertThat(customerManager.isRegistered(email)).isTrue();
    }

    @And("the customer has exactly {int} Customer Account")
    public void customerHasAccountCount(int count) {
        Customer customer = customerManager.getCustomer(email);

        assertThat(customer).isNotNull();

        int actualCount = customer.getCustomerAccount() != null ? 1 : 0;

        assertThat(actualCount).isEqualTo(count);
    }

    @When("the customer registers again with the email {string}")
    public void customerRegistersAgain(String email) {
        this.email = email;

        registrationSuccessful = customerManager.createCustomer(name, email);
    }

    @Then("the registration is rejected")
    public void registrationIsRejected() {
        assertThat(registrationSuccessful).isFalse();
    }

    @And("the number of registered Customers remains {int}")
    public void registeredCustomerCountRemains(int count) {
        assertThat(customerManager.countCustomersByEmail(email))
                .isEqualTo(count);
    }

    @Given("no Customers are registered")
    public void noCustomersAreRegistered() {
        assertThat(customerManager.getCustomers()).isEmpty();
    }

    @When("the following Customers register:")
    public void multipleCustomersRegister(DataTable dataTable) {
        List<Map<String, String>> rows =
                dataTable.asMaps(String.class, String.class);

        for (Map<String, String> row : rows) {
            assertThat(customerManager.createCustomer(
                    row.get("name"), row.get("email"))).isTrue();
        }
    }

    @Then("exactly {int} Customers are registered")
    public void registeredCustomerCount(int expectedCount) {
        assertThat(customerManager.getCustomers())
                .hasSize(expectedCount);
    }

    @And("each Customer has a unique Customer Account ID")
    public void customerAccountIDsAreUnique() {
        Set<Integer> accountIDs = new HashSet<>();

        for (Customer customer : customerManager.getCustomers()) {
            assertThat(customer.getCustomerAccount()).isNotNull();

            int accountID = customer.getCustomerAccount().getAccountID();

            assertThat(accountIDs.add(accountID)).isTrue();
        }
    }

    // C-1.1b: Initial Account Balance

    @Then("the Customer Account has a balance of {double} EUR")
    public void customerAccountHasBalance(double expectedBalance) {
        Customer customer = customerManager.getCustomer(email);

        assertThat(customer).isNotNull();
        assertThat(customer.getCustomerAccount()).isNotNull();
        assertThat(customer.getCustomerAccount().getBalance())
                .isEqualTo(expectedBalance);
    }

    // C-1.1c: View Account Data

    @When("the customer views their account data")
    public void customerViewsAccountData() {
        viewedCustomer = customerManager.viewCustomer(email);

        assertThat(viewedCustomer).isNotNull();
    }

    @Then("the customer's name is displayed as {string}")
    public void customerNameIsDisplayed(String name) {
        assertThat(viewedCustomer.getName()).isEqualTo(name);
    }

    @And("the customer's email is displayed as {string}")
    public void customerEmailIsDisplayed(String email) {
        assertThat(viewedCustomer.getEmail()).isEqualTo(email);
    }

    @And("the Customer Account ID is displayed")
    public void customerAccountIDIsDisplayed() {
        assertThat(viewedCustomer.getCustomerAccount()).isNotNull();
        assertThat(viewedCustomer.getCustomerAccount()
                .getAccountID()).isPositive();
    }
}