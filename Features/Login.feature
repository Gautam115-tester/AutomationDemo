
Feature: login

  @positive
  Scenario: verify the functionality of login by providing valid data
    Given Launch an ChromeBrowser
    And Navigate to praticetestautomation site.
    When Enter username "student" into username field.
    And Enter password "Password123" into password field.
    And Click on submit button.
    Then validate "Logged In Successfully" present in webelement.
    And Close the browser.

 