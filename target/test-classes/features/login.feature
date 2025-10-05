Feature: Login functionality

  Scenario: Successful login with valid credentials
    Given user launches the browser
    When user opens the application
    And user enters valid username and password
    Then user should be logged in successfully
