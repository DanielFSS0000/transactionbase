Feature: Add transaction

  Scenario: Add new transaction
    Given Pepito is logged into the application
      | user | pass |
    When Pepito enters the required information for the new transaction
    |22-09-2025|500|transaction testing description|
    Then Pepito should see a new transaction in the transaction list with correct details