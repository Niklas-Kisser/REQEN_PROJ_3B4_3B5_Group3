Feature: Epic C-1 - Get an account

  @C-1.1a
  Scenario Outline: Successful registration
    Given "<name>" with email "<email>" is not registered yet
    When the customer registers with the name "<name>" and the email "<email>" and password "<password>"
    Then the customer is registered as a Customer
    And the customer has exactly 1 Customer Account

    Examples:
      | name         | email             | password |
      | Anna Miller  | anna@example.com  | Test123! |
      | Emir Yılmaz  | emir@example.com  | Test123! |
      | Alex Rossi   | alex@example.com  | Test123! |
      | Amara Okafor | amara@example.com | Test123! |
      | Linh Nguyễn  | linh@example.com  | Test123! |

  @C-1.1a
  Scenario: Duplicate registration
    Given "Anna Miller" with email "anna@example.com" is already registered
    When the customer registers again with the email "anna@example.com" and password "Test123!"
    Then the registration is rejected
    And the number of registered Customers remains 1

  @C-1.1a
  Scenario: Registration of multiple customers
    Given no Customers are registered
    When the following Customers register:
      | name         | email             | password |
      | Anna Miller  | anna@example.com  | Test123! |
      | Emir Yılmaz  | emir@example.com  | Test123! |
      | Alex Rossi   | alex@example.com  | Test123! |
      | Amara Okafor | amara@example.com | Test123! |
      | Linh Nguyễn  | linh@example.com  | Test123! |
    Then exactly 5 Customers are registered
    And each Customer has a unique Customer Account ID

  @C-1.1b
  Scenario: Initial account balance after registration
    Given "Anna Miller" with email "anna@example.com" is not registered yet
    When the customer registers with the name "Anna Miller" and the email "anna@example.com" and password "Test123!"
    Then the Customer Account has a balance of 0.0 EUR

  @C-1.1c
  Scenario: View account data
    Given "Anna Miller" with email "anna@example.com" is already registered
    When the customer views their account data
    Then the customer's name is displayed as "Anna Miller"
    And the customer's email is displayed as "anna@example.com"
    And the Customer Account ID is displayed

  @C-1.1d
  Scenario: Successfully edit account data
    Given "Anna Miller" with email "anna@example.com" is already registered
    When the customer changes their name to "Anna Novak" and email to "anna.novak@example.com"
    Then the account data is updated
    And the customer's name is displayed as "Anna Novak"
    And the customer's email is displayed as "anna.novak@example.com"
    And the Customer Account ID remains unchanged

  @C-1.1d
  Scenario: Reject an already registered email
    Given "Anna Miller" with email "anna@example.com" is already registered
    And "Alex Rossi" with email "alex@example.com" is already registered
    When the customer with email "anna@example.com" changes their email to "alex@example.com"
    Then the account data update is rejected
    And "anna@example.com" remains registered

  @C-1.1e
  Scenario: Successfully delete an account
    Given "Anna Miller" with email "anna@example.com" is already registered
    When the customer deletes their account
    Then the account is deleted
    And "anna@example.com" is no longer registered

  @C-1.1e
  Scenario: Delete a non-existing account
    Given "Anna Miller" with email "anna@example.com" is not registered yet
    When the customer deletes their account
    Then the account deletion is rejected

# Not needed since Login is not in Scope
#  @C-1.2a
#  Scenario: Successful login
#    Given a Customer named "Anna Miller" is registered with email "anna@example.com" and password "Test123!"
#    When the customer logs in with email "anna@example.com" and password "Test123!"
#    Then the login is successful
#    And the correct Customer Account is selected
#
#  @C-1.2a
#  Scenario: Login with incorrect password
#    Given a Customer named "Anna Miller" is registered with email "anna@example.com" and password "Test123!"
#    When the customer logs in with email "anna@example.com" and password "Wrong123!"
#    Then the login is rejected
#
#  @C-1.2a
#  Scenario: Login with unknown email
#    Given "Anna Miller" with email "anna@example.com" is not registered yet
#    When the customer logs in with email "anna@example.com" and password "Test123!"
#    Then the login is rejected
#
#
#  @C-1.1a @C-1.2a
#  Scenario: Login after successful registration
#    Given "Alex Rossi" with email "alex@example.com" is not registered yet
#    When the customer registers with the name "Alex Rossi" and the email "alex@example.com" and password "Test123!"
#    Then the customer is registered as a Customer
#    When the customer logs in with email "alex@example.com" and password "Test123!"
#    Then the login is successful
#    And the correct Customer Account is selected

  @C-1.1b
  Scenario: Initial balance is zero when another Customer already exists
    Given "Anna Miller" with email "anna@example.com" is already registered
    And "Alex Rossi" with email "alex@example.com" is not registered yet
    When the customer registers with the name "Alex Rossi" and the email "alex@example.com" and password "Test123!"
    Then the Customer Account has a balance of 0.0 EUR

  @C-1.1c @C-1.1d
  Scenario: View account data after an update
    Given "Anna Miller" with email "anna@example.com" is already registered
    When the customer changes their name to "Anna Novak" and email to "anna.novak@example.com"
    Then the account data is updated
    When the customer views their account data
    Then the customer's name is displayed as "Anna Novak"
    And the customer's email is displayed as "anna.novak@example.com"
    And the Customer Account ID remains unchanged