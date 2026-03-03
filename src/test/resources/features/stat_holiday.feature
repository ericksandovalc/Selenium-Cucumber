Feature: Statutory Holiday Calculation

  Scenario Outline: Calculate stat holiday pay for province
    Given I open the Stat Holiday Calculator page
    When I accept the terms and conditions
    And I enter province "<province>", holiday "<holiday>", and gross wages "<grossWages>"
    Then I should see a calculated holiday pay

    Examples:
      | province                | holiday        | grossWages |
      | Ontario                | civic          | 4000       |
      | Alberta                | boxingday      | 3456       |