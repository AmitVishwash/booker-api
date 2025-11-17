@createBooking
Feature: Create Booking functionality

  @booking @positive
  Scenario: Create a successful new booking
    Given the user has valid authentication token
    And the user have booking details with firstname "Amit" lastname "Verma" price 150 depositpaid "true" checkin "2024-01-01" checkout "2024-01-05" needs "Breakfast"
    When the user calls create booking endpoint
    Then the user should receive status code 200 for /booking call
    And the booking should be created successfully
    And the response should contain booking id

  @booking @positive
  Scenario Outline: Create multiple bookings with different guest details
    Given the user has valid authentication token
    And the user have booking details with firstname "<firstname>" lastname "<lastname>" price <price> depositpaid "<depositpaid>" checkin "<checkin>" checkout "<checkout>" needs "<needs>"
    When the user calls create booking endpoint
    Then the user should receive status code 200 for /booking call
    And the booking should be created successfully
    And the response should contain booking id

    Examples:
      | firstname | lastname | price | depositpaid | checkin    | checkout   | needs          |
      | Adrian    | Huna     | 150   | true        | 2024-01-01 | 2024-01-05 | Breakfast      |
      | John      | Doe      | 200   | false       | 2024-02-10 | 2024-02-15 | Late checkout  |
      | Maria     | Rossi    | 300   | true        | 2024-03-05 | 2024-03-12 | Airport pickup |

  @booking @negative @case
  Scenario: Create booking fails when Content-Type header is missing
    Given the user has valid authentication token
    And the user have booking details with firstname "Amit" lastname "Verma" price 150 depositpaid "true" checkin "2024-01-01" checkout "2024-01-05" needs "Breakfast"
    When the user calls create booking endpoint without content type header
    Then the user should receive status code 500 for /booking call

  @booking @negative
  Scenario: Create booking fails when request body property names use incorrect case
    Given the user has valid authentication token
    And the user have booking details with firstname "Amit" lastname "Verma" price 150 depositpaid "true" checkin "2024-01-01" checkout "2024-01-05" needs "Breakfast"
    When the user calls create booking endpoint with incorrect property casing
    Then the user should receive status code 500 for /booking call
