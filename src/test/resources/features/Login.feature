Feature: Application Login

  @regression @DataTable
  Scenario Outline: Login with multiple credentials
    Given user navigates to landing page
    When user login with "<username>" and "<password>"
    Then  home page is displayed
    And validate login successful msg
    Examples:
      | username                   | password   |
      | savitaravindra57@gmail.com | Pass@123   |
      | savitarkalla57@gmail.com   | Savita@123 |

  @regression
  Scenario: Login with valid credentials
    Given user navigates to landing page
    When user login with "savitaravindra57@gmail.com" and "Pass@123"
    Then  home page is displayed
    And validate login successful msg

