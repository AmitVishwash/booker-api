@auth
Feature: Create Authentication Token
  @positive
  Scenario: Create authentication token successfully
    Given the user has valid credentials
    When the user calls create auth endpoint
    Then the user should receive status code 200 for /auth call
    And the user should receive a valid token

  @negative
  Scenario: Unable to create authentication token because of incorrect user name
    Given the user has credentials with incorrect user name
    When the user calls create auth endpoint
    Then the user should receive status code 200 for /auth call
    And the user should not receive a valid token

  @negative
  Scenario: Unable to create authentication token because of incorrect password
    Given the user has credentials with incorrect password
    When the user calls create auth endpoint
    Then the user should receive status code 200 for /auth call
    And the user should not receive a valid token




