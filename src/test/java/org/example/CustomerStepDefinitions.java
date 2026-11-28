package org.example;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import static org.assertj.core.api.Assertions.assertThat;

public class CustomerStepDefinitions {

    private final CustomerManager customerManager = new CustomerManager();
    private String email;
    private boolean registrationSuccessful;

    @Given("{string} with email {string} is not registered yet")
    public void customerIsNotRegisteredYet(String name, String email) {
        this.email = email;
        assertThat(customerManager.isRegistered(email)).isFalse();
    }

    @When("she registers with the name {string} and the email {string}")
    public void sheRegistersWithTheNameAndTheEmail(String name, String email) {
        this.email = email;
        registrationSuccessful = customerManager.createCustomer(name, email);
    }

    @Then("she is registered as a Customer")
    public void sheIsRegisteredAsACustomer() {
        assertThat(registrationSuccessful).isTrue();
        assertThat(customerManager.isRegistered(email)).isTrue();
    }

    @And("she has exactly {int} Customer Account")
    public void sheHasExactlyCustomerAccount(int count) {
        Customer customer = customerManager.getCustomer(email);
        assertThat(customer).isNotNull();

        int actualCount = customer.getCustomerAccount() != null ? 1 : 0;

        assertThat(actualCount).isEqualTo(count);
    }

    @Given("{string} with email {string} is already registered")
    public void customerIsAlreadyRegistered(String name, String email) {
        this.email = email;
        assertThat(customerManager.createCustomer(name, email)).isTrue();
    }

    @When("she registers again with the email {string}")
    public void sheRegistersAgainWithTheEmail(String email) {
        this.email = email;
        registrationSuccessful = customerManager.createCustomer("Anna Miller", email);
    }

    @Then("the registration is rejected")
    public void theRegistrationIsRejected() {
        assertThat(registrationSuccessful).isFalse();
    }

    @Then("the number of registered Customers remains {int}")
    public void theNumberOfRegisteredCustomersRemains(int count) {
        assertThat(customerManager.countCustomersByEmail(email))
                .isEqualTo(count);
    }

    @Then("her Customer Account has a balance of {double} EUR")
    public void customerAccountHasBalance(double expectedBalance) {
        Customer customer = customerManager.getCustomer(email);

        assertThat(customer).isNotNull();
        assertThat(customer.getCustomerAccount()).isNotNull();
        assertThat(customer.getCustomerAccount().getBalance())
                .isEqualTo(expectedBalance);
    }

    // C-1.1c: View Account Data

    private Customer viewedCustomer;

    @When("she views her account data")
    public void sheViewsHerAccountData() {
        viewedCustomer = customerManager.viewCustomer(email);
        assertThat(viewedCustomer).isNotNull();
    }

    @Then("her name is displayed as {string}")
    public void herNameIsDisplayedAs(String name) {
        assertThat(viewedCustomer.getName()).isEqualTo(name);
    }

    @And("her email is displayed as {string}")
    public void herEmailIsDisplayedAs(String email) {
        assertThat(viewedCustomer.getEmail()).isEqualTo(email);
    }

    @And("her Customer Account ID is displayed")
    public void herCustomerAccountIDIsDisplayed() {
        assertThat(viewedCustomer.getCustomerAccount()).isNotNull();
        assertThat(viewedCustomer.getCustomerAccount()
                .getAccountID()).isPositive();
    }
}