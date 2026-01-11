Feature: CURA Healthcare Appointment

  Scenario: User successfully books an appointment
    Given user is on CURA login page
    When user logs in with valid username and password
    And user books an appointment
    Then appointment should be booked successfully
