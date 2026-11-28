Feature: Epic C-1 - Get an account

  @C-1.1a
  Scenario Outline: Successful registration
    Given "<name>" with email "<email>" is not registered yet
    When the customer registers with the name "<name>" and the email "<email>"
    Then the customer is registered as a Customer
    And the customer has exactly 1 Customer Account

    Examples:
      | name         | email             |
      | Anna Miller  | anna@example.com  |
      | Emir Yılmaz  | emir@example.com  |
      | Alex Rossi   | alex@example.com  |
      | Amara Okafor | amara@example.com |
      | Linh Nguyễn  | linh@example.com  |

  @C-1.1a
  Scenario: Duplicate registration
    Given "Anna Miller" with email "anna@example.com" is already registered
    When the customer registers again with the email "anna@example.com"
    Then the registration is rejected
    And the number of registered Customers remains 1

  @C-1.1a
  Scenario: Registration of multiple customers
    Given no Customers are registered
    When the following Customers register:
      | name         | email             |
      | Anna Miller  | anna@example.com  |
      | Emir Yılmaz  | emir@example.com  |
      | Alex Rossi   | alex@example.com  |
      | Amara Okafor | amara@example.com |
      | Linh Nguyễn  | linh@example.com  |
    Then exactly 5 Customers are registered
    And each Customer has a unique Customer Account ID

  @C-1.1b
  Scenario: Initial account balance after registration
    Given "Anna Miller" with email "anna@example.com" is not registered yet
    When the customer registers with the name "Anna Miller" and the email "anna@example.com"
    Then the Customer Account has a balance of 0.0 EUR

  @C-1.1c
  Scenario: View account data
    Given "Anna Miller" with email "anna@example.com" is already registered
    When the customer views their account data
    Then the customer's name is displayed as "Anna Miller"
    And the customer's email is displayed as "anna@example.com"
    And the Customer Account ID is displayed