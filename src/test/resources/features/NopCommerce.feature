Feature: NopCommerce End-to-End Flow

  Scenario: Register, Login, Add item to cart, and Checkout
    Given I am on the NopCommerce home page
    When I register a new user
    And I log in with the new user
    And I add a book to the shopping cart
    And I checkout the order
    Then I should see the order confirmation message
