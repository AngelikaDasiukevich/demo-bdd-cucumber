Feature: Test scenarios for Login

  Scenario: Validate Account Page Title
    Given User open Home page
    And User click Accept Cookies Button
    When User click Account Button
    Then Verify Title text is "Create your International Cycling Club account"