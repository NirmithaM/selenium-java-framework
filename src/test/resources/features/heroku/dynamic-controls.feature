@heroku @dynamic-controls
Feature: Heroku Dynamic Controls

  Background:
    Given I am on the Heroku dynamic controls page

  @smoke
  Scenario: Verify initial dynamic controls
    Then the initial dynamic controls should match configured test data

  @regression
  Scenario: Remove the checkbox
    When I remove the checkbox
    Then the checkbox should be removed with the configured message

  @regression
  Scenario: Add the checkbox after removal
    When I remove the checkbox
    And I add the checkbox
    Then the checkbox should be restored with the configured message

  @regression
  Scenario: Enable the text input
    When I enable the text input
    Then the text input should be enabled with the configured message

  @regression
  Scenario: Disable the text input after enabling it
    When I enable the text input
    And I disable the text input
    Then the text input should be disabled with the configured message