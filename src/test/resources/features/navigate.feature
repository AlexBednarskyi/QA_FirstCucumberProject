Feature: HomePage

@navigate
  Scenario: Verify HomePage title is displayed
    Given User launches Chrome browser
    When User opens HomePage
    Then User verify HomePage title is displayed
  And User quites browser