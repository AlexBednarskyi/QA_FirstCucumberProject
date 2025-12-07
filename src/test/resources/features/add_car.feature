@validData
Feature: Add new car

  Scenario: Add new car with valid data
    Given user is on home page
    And user is logged in with valid credentials
    When user opens Add car form
    And user fills Add car form with valid data
    And user submits car form
    Then new car appears in the list
