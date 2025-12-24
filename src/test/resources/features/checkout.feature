Feature: Checkout flow

  @checkout
  Scenario: User can complete checkout with one product
    Given User is logged in as "standard_user"
    And User has "Sauce Labs Backpack" in the cart
    When User goes to the cart page
    And User clicks on checkout
    And User fills checkout data with first name "Test", last name "User" and zip "11000"
    And User finishes the order
    Then User should see order confirmation
