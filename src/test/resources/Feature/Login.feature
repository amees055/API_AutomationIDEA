Feature: User Authentication API Validation

  @login
  Scenario: Verify user can login successfully and generate an auth token
    Given The Auth API base URIs is configured
    When I send a POST request to "/auth/login" with username "emilys" and password "emilyspass"
    Then The response status code should be 200
    And The response should contain a valid "accessToken"