Feature: BookMyShow Movie Ticket Booking
  As a user
  I want to book movie tickets on BookMyShow
  So that I can watch a movie in theater

  @UI @BookMyShow
  Scenario: Book movie tickets on BookMyShow
    Given user is on BookMyShow homepage
    When user selects "Mumbai" as city
    And user searches for movie "Latest Movie"
    And user selects the first available show
    And user selects "2" seats
    And user selects available seats
    And user proceeds to payment
    Then booking summary should be displayed correctly

  @UI @BookMyShow
  Scenario Outline: Book movie tickets for different cities and seats
    Given user is on BookMyShow homepage
    When user selects "<city>" as city
    And user searches for movie "<movie>"
    And user selects the first available show
    And user selects "<numberOfSeats>" seats
    And user selects available seats
    And user proceeds to payment
    Then booking summary should be displayed correctly

    Examples:
      | city    | movie         | numberOfSeats |
      | Mumbai  | Latest Movie  | 2            |
      | Delhi   | Latest Movie  | 3            |
      | Bengaluru| Latest Movie | 4            |