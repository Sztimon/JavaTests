Feature: Google Search Functionality

  Scenario: User searches for a term on Google
    Given a user is on the Google homepage
    When the user searches for "Playwright Java"
    Then "Playwright" should be displayed in the search results