Feature: In this we validate cart added is displayed as expected

  @checkoutProduct
  Scenario: place order for Brocolli - 1 Kg 3 quantity
    Given user is on grean cart landing page
    When user provide short name "Tomato" and extract full name
    And I add "Tomato" product which is search
    And I procced to checkout and validate Items
    And I wait for "3" seconds
    Then I see promo code is displayed
    And I enter Promo code "Automation" inside text box
    And I click on "Place Order" button
    And I wait for "3" seconds
