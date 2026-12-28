@searchProduct
Feature: This is all about seach and place order https://rahulshettyacademy.com/seleniumPractise/#/

  @searchExperience
  Scenario: search Experience product home page and offer page
    Given user is on grean cart landing page
    When user provide short name "Tomato" and extract full name
    And I click on the "Top Deals" link text
    And I switch to the newly opened window
    And I wait for "5" seconds
    And I search for product using short name "Tomato"
    Then I see offer page product name equal to landing page

  @Outlinesearch
  Scenario Outline: search Experience product home page and offer page
    Given user is on grean cart landing page
    When user provide short name "<Vegetable>" and extract full name
    And I click on the "Top Deals" link text
    And I switch to the newly opened window
    And I wait for "5" seconds
    And I search for product using short name "<Vegetable>"
    Then I see offer page product name equal to landing page
    Examples:
      | Vegetable |
      | Tomato    |
      | Mango     |

  @Outlinesearch1
  Scenario Outline: search Experience product home page and offer page
    Given user is on grean cart landing page
    When user provide short name "<Vegetable>" and extract full name
    And I click on the "Top Deals" link text
    And I switch to the newly opened window
    And I wait for "5" seconds
    And I search for product using short name "<Vegetable>"
    Then I see offer page product name equal to landing page
    Examples:
      | Vegetable  |
      | Strawberry |
      | Beans      |