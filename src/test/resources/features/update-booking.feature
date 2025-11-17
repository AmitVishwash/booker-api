@updateBooking
Feature: Update Booking details

  @positive
  Scenario: Successfully update an existing booking
    Given the user has valid authentication token
    And the user has an existing booking
    And the user has updated booking details with firstname "James" lastname "Brown" price 111 depositpaid "true" checkin "2018-01-01" checkout "2019-01-01" needs "Breakfast"
    When the user calls update booking endpoint
    Then the user should receive status code 200 for update booking api call
    And the booking should be updated successfully

  @negative
  Scenario: Update booking fails when auth token is missing
    Given the user has valid authentication token
    And the user has an existing booking
    And the user has updated booking details with firstname "James" lastname "Brown" price 111 depositpaid "true" checkin "2018-01-01" checkout "2019-01-01" needs "Breakfast"
    When the user calls update booking endpoint without auth token
    Then the user should receive status code 403 for update booking api call