@login
Feature: Login Validation
Background: the user in the login page
  
  Scenario Outline: login with valid details
    When he enters the valid "priyadharsh" and "Priya@123"
    Then he goes to home page

  Scenario Outline: login with invalid details
    When he enters invalid details "aaa" and "123"
    Then he gets error
    
 
