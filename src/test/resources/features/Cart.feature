Feature: User select items


  Background:
    Given the user is on the serenity demo page
    When attempts to log in
      | user          | pass         |
      | standard_user | secret_sauce |

  @E2E
  Scenario Outline: testing the selection items
   # Given the user is on the serenity demo page
    When user select item
    Then will validate the selected items <message2> and <message3>
    Examples:
      | message2            | message3              |
      | Sauce Labs Backpack | Sauce Labs Bike Light |
