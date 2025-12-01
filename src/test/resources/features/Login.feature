Feature: Login on the website

  @E2E
  Scenario Outline: testing the login module
    Given the user is on the serenity demo page
    When attempts to log in
      | user          | pass         |
      | standard_user | secret_sauce |
    Then will validate the text on screen <message>
    Examples:
      | message   |
      | Swag Labs |

