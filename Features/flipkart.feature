Feature: Add to cart

  @flipkart  @valid  @smoke @regression
  Scenario: Validate Add to cart button by click on it.
    Given User launch an Chrome Browser
    And User Navigate to the Flipkart.com
    And User Search "Mobile" as a product.
    And Select first "mobile" as a product.
    When Click on Add to cart button.
    Then After Click on Add to card user should be directed to ViewCart page And Validate user has been redirected to the viewpage by using page title.

  @flipkart @invalid  @regression
  Scenario: Validate Add to cart button by click on it.
    Given User launch an Chrome Browser
    And User Navigate to the Flipkart.com
    And User Search "Laptop" as a product.
    And Select first "Laptop" as a product.
    When Click on Add to cart button.
    Then After Click on Add to card user should be directed to ViewCart page And Validate user has been redirected to the viewpage by using page title.

    
     @flipkart
  Scenario: Validate Buy NOW button by click on it.
    Given User launch an Chrome Browser
    And User Navigate to the Flipkart.com
    And User Search "Laptop" as a product.
    And Select first "Laptop" as a product.
    When Click on BuyNow button.
    Then After Click on BUYNOW user should be directed to BUYNOW page And Validate user has been redirected to the BUYNOW by using page title.
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    