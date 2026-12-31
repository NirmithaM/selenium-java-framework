@heroku @dropdown
Feature: Heroku Dropdown List

  Background:
    Given I am on the Heroku dropdown page

  @smoke
  Scenario: Verify default dropdown option and available options
    Then the default dropdown option should be selected
    And the dropdown should contain all configured options

  @regression
  Scenario Outline: Select dropdown option using visible text
    When I select "<option>" from the dropdown by visible text
    Then the selected dropdown option should be "<option>"

    Examples:
      | option  |
      | Option 1 |
      | Option 2 |

  @regression
  Scenario: Select dropdown option using value
    When I select an option with value "2" from the dropdown
    Then the selected dropdown option should be "Option 2"

  @regression
  Scenario: Select dropdown option using index
    When I select the dropdown option at index 1
    Then the selected dropdown option should be "Option 1"