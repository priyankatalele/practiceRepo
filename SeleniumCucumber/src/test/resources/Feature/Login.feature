Feature: Test login functionality

 /* Scenario: Login successfully with valid id and password
    Given on login page
    When enter valid username and password
    And click on submit button
    Then validate the outcomes  */

  Scenario Outline: Login successfully with valid id and password
    Given on login page
    When User enters username "<username>" and password "<password>"
    And click on submit button
    Then validate the outcomes

    Examples: 
      | username | password    | message             |
      | student  | Password123 | Login successful    |
      | student  | wrongPass   | Invalid credentials |
      | testUser | Password123 | Invalid credentials |
