@ControlTest
Feature: Control Screen

  Scenario: Verify Control screen functionality
    Given the user opens the Control screen

    When the user swipes left
    Then the Control title should be "CONTROLS"
    And the Ready status should be "READY"

    When the user swipes up
    Then the Performance text should be "PERFORMANCE"

    When the user toggles Hill Hold
    And the user toggles ABS or Rear ABS
    And the user toggles Traction Control
    And the user adjusts Regen
    And the user clicks Violette
    And the user opens Crash Alert
    And the user handles ACWS
    And the user resets Trips
    And the user opens Console
    And the user selects Day Auto or Night mode
    And the user verifies Bluetooth

    Then all Control interactions should complete successfully