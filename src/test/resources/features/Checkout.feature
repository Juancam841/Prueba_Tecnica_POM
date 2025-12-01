Feature: User select items


  Background:
    Given the user is on the serenity demo page
    When attempts to log in
      | user          | pass         |
      | standard_user | secret_sauce |
    When user select item

  @E2E
  Scenario Outline: testing the checkout
    When attempts to checkout
    And  user fill the checkout form
      | name | lastname | zip   |
      | John | Doe      | 12345 |
    Then will validate the checkout  <message> and <total>
    Examples:
      | message                   | total         |
      | Thank you for your order! | Total: $43.18 |


