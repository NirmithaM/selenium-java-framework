@heroku @javascript-alerts
Feature: Heroku JavaScript Alerts

  Background:
    Given I am on the Heroku JavaScript alerts page

  @smoke
  Scenario: Accept JavaScript Alert
    When I click the JS Alert button
    Then the alert message should match configured section "alert"
    When I accept the browser alert
    Then the page result should match configured result "alertAccepted"

  @regression
  Scenario: Accept JavaScript Confirm
    When I click the JS Confirm button
    Then the alert message should match configured section "confirm"
    When I accept the browser alert
    Then the page result should match configured result "confirmAccepted"

  @regression
  Scenario: Dismiss JavaScript Confirm
    When I click the JS Confirm button
    Then the alert message should match configured section "confirm"
    When I dismiss the browser alert
    Then the page result should match configured result "confirmDismissed"

  @regression
  Scenario: Enter text in JavaScript Prompt
    When I click the JS Prompt button
    Then the alert message should match configured section "prompt"
    When I enter the configured text in the prompt and accept it
    Then the page result should match configured result "promptAccepted"