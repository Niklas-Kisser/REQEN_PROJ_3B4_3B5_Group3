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
    private String previousEmail;
    private boolean registrationSuccessful;
    private Customer viewedCustomer;
    private boolean updateSuccessful;
    private boolean deletionSuccessful;
    private int previousAccountID;
    //private Customer loggedInCustomer;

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

        assertThat(customerManager.createCustomer(
                name, email, "Test123!")).isTrue();
    }

    @When("the customer registers with the name {string} and the email {string} and password {string}")
    public void customerRegisters(String name, String email, String password) {
        this.name = name;
        this.email = email;

        registrationSuccessful = customerManager.createCustomer(
                name, email, password);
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

    @When("the customer registers again with the email {string} and password {string}")
    public void customerRegistersAgain(String email, String password) {
        this.email = email;

        registrationSuccessful = customerManager.createCustomer(
                name, email, password);
    }

    @Then("the registration is rejected")
    public void registrationIsRejected() {
        assertThat(registrationSuccessful).isFalse();
    }

    @And("the number of registered Customers remains {int}")
    public void registeredCustomerCountRemains(int count) {
        assertThat(customerManager.getCustomers()).hasSize(count);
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
                    row.get("name"),
                    row.get("email"),
                    row.get("password"))).isTrue();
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

    // C-1.1d: Edit Account Data

    @When("the customer changes their name to {string} and email to {string}")
    public void customerEditsAccountData(String newName, String newEmail) {
        Customer customer = customerManager.getCustomer(email);

        assertThat(customer).isNotNull();

        previousAccountID = customer.getCustomerAccount().getAccountID();
        previousEmail = email;

        updateSuccessful = customerManager.updateCustomer(
                email, newName, newEmail);

        if (updateSuccessful) {
            this.name = newName;
            this.email = newEmail;
            viewedCustomer = customerManager.viewCustomer(newEmail);
        }
    }

    @Then("the account data is updated")
    public void accountDataIsUpdated() {
        assertThat(updateSuccessful).isTrue();
        assertThat(viewedCustomer).isNotNull();
        assertThat(customerManager.isRegistered(email)).isTrue();

        if (!previousEmail.equals(email)) {
            assertThat(customerManager.isRegistered(previousEmail))
                    .isFalse();
        }
    }

    @And("the Customer Account ID remains unchanged")
    public void customerAccountIDRemainsUnchanged() {
        assertThat(viewedCustomer.getCustomerAccount().getAccountID())
                .isEqualTo(previousAccountID);
    }

    @When("the customer with email {string} changes their email to {string}")
    public void customerChangesEmail(String currentEmail, String newEmail) {
        Customer customer = customerManager.getCustomer(currentEmail);

        updateSuccessful = customerManager.updateCustomer(
                currentEmail, customer.getName(), newEmail);
    }

    @Then("the account data update is rejected")
    public void accountDataUpdateIsRejected() {
        assertThat(updateSuccessful).isFalse();
    }

    @And("{string} remains registered")
    public void customerRemainsRegistered(String email) {
        assertThat(customerManager.isRegistered(email)).isTrue();
    }

    // C-1.1e: Delete Account

    @When("the customer deletes their account")
    public void customerDeletesAccount() {
        deletionSuccessful = customerManager.deleteCustomer(email);
    }

    @Then("the account is deleted")
    public void accountIsDeleted() {
        assertThat(deletionSuccessful).isTrue();
    }

    @And("{string} is no longer registered")
    public void customerIsNoLongerRegistered(String email) {
        assertThat(customerManager.isRegistered(email)).isFalse();
        assertThat(customerManager.getCustomer(email)).isNull();
    }

    @Then("the account deletion is rejected")
    public void accountDeletionIsRejected() {
        assertThat(deletionSuccessful).isFalse();
    }

    // C-1.2a: Log in
 /*
    @Given("a Customer named {string} is registered with email {string} and password {string}")
    public void customerIsRegisteredWithCredentials(
            String name, String email, String password) {

        this.email = email;

        assertThat(customerManager.createCustomer(
                name, email, password)).isTrue();
    }

    @When("the customer logs in with email {string} and password {string}")
    public void customerLogsIn(String email, String password) {
        loggedInCustomer = customerManager.login(email, password);
    }

    @Then("the login is successful")
    public void loginIsSuccessful() {
        assertThat(loggedInCustomer).isNotNull();
    }

    @And("the correct Customer Account is selected")
    public void correctCustomerAccountIsSelected() {
        Customer expectedCustomer = customerManager.getCustomer(email);

        assertThat(expectedCustomer).isNotNull();
        assertThat(loggedInCustomer.getCustomerAccount())
                .isSameAs(expectedCustomer.getCustomerAccount());
    }

    @Then("the login is rejected")
    public void loginIsRejected() {
        assertThat(loggedInCustomer).isNull();
    }
    */
}