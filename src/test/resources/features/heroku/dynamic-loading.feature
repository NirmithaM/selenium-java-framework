@heroku @dynamic-loading
Feature: Heroku Dynamic Loading

  Scenario Outline: Verify dynamically loaded page elements
    Given I am on Heroku dynamic loading example <exampleNumber>
    Then the result element should initially match example <exampleNumber>
    When I click the Start button
    Then the dynamically loaded result should display the expected message

    Examples:
      | exampleNumber |
      | 1             |
      | 2             |