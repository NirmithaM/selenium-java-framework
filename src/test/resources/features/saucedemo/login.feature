@saucedemo

Feature: SauceDemo Login

  Background:
    Given user is on the SauceDemo login page

  @smoke @positive
  Scenario: Login with valid credentials
    When user logs in with valid credentials
    Then user should navigate to the products page

  @negative
  Scenario: Login with invalid credentials
    When user logs in with invalid credentials
    Then an appropriate login error should be displayed

  @negative @regression
  Scenario: Login with locked user
    When user logs in with locked user credentials
    Then a locked user error should be displayed