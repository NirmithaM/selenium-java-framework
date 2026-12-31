@heroku @multiple-windows
Feature: Heroku Multiple Windows

  Background:
    Given I am on the Heroku multiple windows page

  @smoke
  Scenario: Open a new window and switch between windows
    When I open the link in a new browser window
    Then two browser windows should be open
    And the new browser window should display the configured heading
    When I switch back to the parent window
    Then the parent window should display the configured heading

  @regression
  Scenario: Close the new window and return to the parent
    When I open the link in a new browser window
    Then the new browser window should display the configured heading
    When I close the new window and return to the parent
    Then only the parent browser window should remain open
    