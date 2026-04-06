Feature: OrangeHRM Login
  As a user
  I want to log into the OrangeHRM dashboard

  @Smoke
  Scenario Outline: Successful login with valid credentials
    Given the user is on the OrangeHRM login page
    When the user enters valid username "<username>" and password "<password>"
    Then the user should be redirected to the dashboard

    Examples:
      | username | password |
      | Admin    | admin123 |

  @Piyush
  Scenario Outline: Successful login with valid credentials
    Given the user is on the OrangeHRM login page
    When the user enters valid username "<username>" and password "<password>"
    Then the user should be redirected to the dashboard

    Examples:
      | username | password |
      | Admin    | admin123 |
      | Adm      | admin12  |