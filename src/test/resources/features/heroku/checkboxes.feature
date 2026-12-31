@heroku @checkboxes
Feature: Heroku Checkboxes

  Background:
    Given I am on the Heroku checkboxes page

  @smoke
  Scenario: Verify default checkbox states
    Then the default checkbox states should match configured test data
    And all checkboxes should be displayed and enabled

  @regression
  Scenario: Check the first checkbox
    When I check checkbox 1
    Then checkbox 1 should be checked

  @regression
  Scenario: Uncheck the second checkbox
    When I uncheck checkbox 2
    Then checkbox 2 should be unchecked