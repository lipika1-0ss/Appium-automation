@Assist

Feature: Assist and feedback functionality
//Define test scenarios in Gherkin syntax.
  Scenario: Navigate to Assist and verify interactions
    Given the user opens the Assist screen
    When the user clicks Feedback
    And the user enters feedback description
    And the user submits the report issue
    And the user opens the user manual
    And the user opens lockdown
    And the user opens roadside assist
    And the user opens uv squadron
    And the user opens contact us
    Then all Assist interactions should complete successfully
