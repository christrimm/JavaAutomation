@api
Feature: User Login API

  @auth
  Scenario: Successful login via API
    Given the API is running
    When I send a login request with valid credentials
    Then the API should return a status code 200
    And the response should contain an authentication token
  
  @register
  Scenario: Account created successfuly
    Given the API is running
    When I register a new account
    Then the API should return a status code 201
    And the response confirms the user was created
  
  @getUser
  Scenario: Get the currently authenticated using a valid bearer token
    Given the API is running
    When I send a login request with valid credentials
    Then I extract the authentication token
    And I request the current user profile using the token
    Then the API should return a status code 200
    And the user profile response should match the schema

  @getEvents
  Scenario: Get the currently authenticated using a valid bearer token
    Given the API is running
    When I send a login request with valid credentials
    Then I extract the authentication token
    Then I request a list of events
    And the API should return a status code 200
    Then the events reponse should match the schema

  @createEvent
  Scenario: Create a new events
    Given the API is running
    When I send a login request with valid credentials
    Then I extract the authentication token
    Then I create a new event
    And the API should return a status code 201
    Then the events response should match the schema

  @updateEvent
  Scenario: Update an existing event
    Given the API is running
    When I send a login request with valid credentials
    And I extract the authentication token
    Then I request a list of events
    And I extract the ID from the fourth event
    Then I update the fourth event with new details
    And the API should return a status code 200
    Then the events response should match the schema

  @createAndDeleteEvent
  Scenario: Create and delete an event
    Given the API is running
    When I send a login request with valid credentials
    And I extract the authentication token
    When I create a new event
    Then the API should return a status code 201
    And I extract the ID from the created event
    Then I delete the fourth event
    Then the API should return a status code 200
    And the event should no longer exist

  @deleteEvent
  Scenario: Delete an existing event
    Given the API is running
    When I send a login request with valid credentials
    And I extract the authentication token
    Then I request a list of events
    And I extract the ID from the fourth event
    Then I delete the fourth event
    And the API should return a status code 200
    And the event should no longer exist

  @getBookings
  Scenario: Get the complete list of bookings
    Given the API is running
    When I send a login request with valid credentials
    Then I extract the authentication token
    Then I request a list of bookings
    And the API should return a status code 200
    Then the bookings response should match the schema
  
  @postBooking
  Scenario: Create a new booking
    Given the API is running
    When I send a login request with valid credentials
    Then I extract the authentication token
    Then I create a new booking
    And the API should return a status code 201
    Then the booking response should match the schema
