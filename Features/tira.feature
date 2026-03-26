Feature: Search
@tira  
  Scenario Outline: Verify the functionality of search by providing search data.
    Given launch chrome browser.
    And Navigate to tirabeauty.com site.
    When Search "<Search>" as a product in Search element.
    Then Verify page title "<ExpectedURL>" vs Actual url.

    Examples: 
      | Search      | ExpectedURL                                        |
      | shampoo     | https://www.tirabeauty.com/products/?q=shampoo     |
      | hair oil    | https://www.tirabeauty.com/products/?q=hair%20oil  |
      | lipstick    | https://www.tirabeauty.com/products/?q=lipsti   |
      | moisturiser | https://www.tirabeauty.com/products/?q=moisturiser |
