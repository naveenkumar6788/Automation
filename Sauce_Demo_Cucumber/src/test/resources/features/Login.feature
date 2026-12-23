Feature: Login Page Functionality

  Background:
    Given user on the sauceDemo Website

  Scenario: Login with valid username and password
    When enter the username "standard_user" and password "secret_sauce"
    And user click on the login button
    Then user enter into the Inventory page

  Scenario: Login with empty username
    When enter the username "" and password "secret_sauce"
    And user click on the login button
    Then user should see error message "Epic sadface: Username is required"
    And user should not enter into the Inventory page

  Scenario: Login with empty password
    When enter the username "standard_user" and password ""
    And user click on the login button
    Then user should see error message "Epic sadface: Password is required"
    And user should not enter into the Inventory page

  Scenario: Login with empty username and password
    When enter the username "" and password ""
    And user click on the login button
    Then user should see error message "Epic sadface: Username is required"
    And user should not enter into the Inventory page

  Scenario: Login with invalid username
    When enter the username "invalid_user" and password "secret_sauce"
    And user click on the login button
    Then user should see error message "Epic sadface: Username and password do not match any user in this service"
    And user should not enter into the Inventory page

  Scenario: Login with invalid password
    When enter the username "standard_user" and password "wrong_password"
    And user click on the login button
    Then user should see error message "Epic sadface: Username and password do not match any user in this service"
    And user should not enter into the Inventory page

  Scenario: Login with invalid username and password
    When enter the username "invalid_user" and password "wrong_password"
    And user click on the login button
    Then user should see error message "Epic sadface: Username and password do not match any user in this service"
    And user should not enter into the Inventory page
