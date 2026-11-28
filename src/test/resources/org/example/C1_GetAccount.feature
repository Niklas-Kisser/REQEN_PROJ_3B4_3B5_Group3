Feature: Epic C-1 - Get an account

  @C-1.1a
  Scenario: Successful registration
    Given "Anna Miller" with email "anna@example.com" is not registered yet
    When she registers with the name "Anna Miller" and the email "anna@example.com"
    Then she is registered as a Customer
    And she has exactly 1 Customer Account

  @C-1.1a
  Scenario: Duplicate registration
    Given "Anna Miller" with email "anna@example.com" is already registered
    When she registers again with the email "anna@example.com"
    Then the registration is rejected
    And the number of registered Customers remains 1

  @C-1.1b
  Scenario: Initial account balance after registration
    Given "Anna Miller" with email "anna@example.com" is not registered yet
    When she registers with the name "Anna Miller" and the email "anna@example.com"
    Then her Customer Account has a balance of 0.0 EUR

  @C-1.1c
  Scenario: View account data
    Given "Anna Miller" with email "anna@example.com" is already registered
    When she views her account data
    Then her name is displayed as "Anna Miller"
    And her email is displayed as "anna@example.com"
    And her Customer Account ID is displayed