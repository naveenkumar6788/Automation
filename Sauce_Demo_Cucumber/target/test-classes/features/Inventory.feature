Feature: Inventory Page Functionality

  Background:
    Given user on the sauceDemo Website
    When enter the username "standard_user" and password "secret_sauce"
    And user click on the login button

#   @Title
  Scenario: verify invenory title page
    Then user should see the inventory page title "Products"

  Scenario: Verify all products are displayed
    Then user should see 6 products

  Scenario: Verify product names are displayed
    Then user should see product names
