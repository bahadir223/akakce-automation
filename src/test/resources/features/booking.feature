Feature: Restful Booker API Tests

  Scenario: Create authentication token
    Given user creates a token with valid credentials

  Scenario: Get all bookings
    Given user gets all bookings

  Scenario: Create a new booking
    Given user creates a new booking
    Then booking id should be returned

  Scenario: Get booking by id
    Given user gets booking by id
    Then booking details should be returned

  Scenario: Update booking
    Given user updates the booking
    Then booking should be updated successfully

  Scenario: Partially update booking
    Given user partially updates the booking
    Then booking should be partially updated successfully

  Scenario: Delete booking
    Given user deletes the booking
    Then booking should be deleted successfully