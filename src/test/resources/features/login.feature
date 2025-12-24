Feature: Login functionality

  @login @positive
  Scenario: User successfully logs in with standard_user
    Given User is on the Swag Labs login page
    When User enters username "standard_user" and password "secret_sauce"
    And User clicks login button
    Then User should be redirected to inventory page

  @login @negative
  Scenario: User cannot log in with locked_out_user
    Given User is on the Swag Labs login page
    When User enters username "locked_out_user" and password "secret_sauce"
    And User clicks login button
    Then User should see error "Sorry, this user has been locked out"
    And User should remain on login page