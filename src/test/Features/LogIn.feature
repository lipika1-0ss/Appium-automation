@LogIn

Feature: Login functionality

  Scenario: User logs into the application using phone number and OTP

    Given the user clicks on Get Started
    When the user clicks on the phone number field
    And the user enters the phone number
    And the user clicks Continue
    And the user clicks the OTP field
    And the user enters the OTP
    Then the user clicks OTP Continue