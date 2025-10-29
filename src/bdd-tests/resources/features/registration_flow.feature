@registration @smoke
Feature: User Registration Flow
  As a new user
  I want to register for an account
  So that I can access the application features

  Background:
    Given the application is accessible
    And the user is on the login page

  @positive @registration_success
  Scenario: Successful user registration with valid information
    Given the user clicks on the registration button
    When the user enters a valid email address "testuser@example.com"
    And the user clicks continue on the email page
    And the user fills in personal information:
      | First Name | Last Name | Password |
      | John       | Doe       | Test123! |
    And the user clicks continue on the personal information page
    And the user fills in organization details:
      | Organization Name | Organization Size |
      | Test Company      | 1-75             |
    And the user selects "Architecture" as the industry
    And the user selects "Australia" as the data storage region
    And the user clicks continue on the organization page
    And the user fills in billing information:
      | First Name | Last Name | Address        | City      | State | Country | ZIP   | Card Number    | Expiry | CVV |
      | John       | Doe       | 123 Test St    | Sydney    | NSW   | Australia| 2000 | 4242424242424242| 12/25  | 123 |
    And the user clicks start trial
    Then the user should be successfully registered
    And the user should receive a confirmation email

  @negative @invalid_email
  Scenario: Registration fails with invalid email format
    Given the user clicks on the registration button
    When the user enters an invalid email address "invalid-email"
    And the user clicks continue on the email page
    Then the user should see an error message "Please enter a valid email address"

  @negative @empty_fields
  Scenario: Registration fails with empty required fields
    Given the user clicks on the registration button
    When the user enters a valid email address "testuser@example.com"
    And the user clicks continue on the email page
    And the user leaves the first name field empty
    And the user fills in the last name "Doe"
    And the user enters password "Test123!"
    And the user clicks continue on the personal information page
    Then the user should see an error message "First name is required"

  @negative @password_mismatch
  Scenario: Registration fails with password confirmation mismatch
    Given the user clicks on the registration button
    When the user enters a valid email address "testuser@example.com"
    And the user clicks continue on the email page
    And the user fills in personal information:
      | First Name | Last Name | Password  | Confirm Password |
      | John       | Doe       | Test123!  | DifferentPass    |
    And the user clicks continue on the personal information page
    Then the user should see an error message "Passwords do not match"

  @negative @invalid_card
  Scenario: Registration fails with invalid payment information
    Given the user clicks on the registration button
    When the user enters a valid email address "testuser@example.com"
    And the user clicks continue on the email page
    And the user fills in personal information:
      | First Name | Last Name | Password |
      | John       | Doe       | Test123! |
    And the user clicks continue on the personal information page
    And the user fills in organization details:
      | Organization Name | Organization Size |
      | Test Company      | 1-75             |
    And the user selects "Architecture" as the industry
    And the user selects "Australia" as the data storage region
    And the user clicks continue on the organization page
    And the user fills in billing information with invalid card:
      | First Name | Last Name | Address        | City      | State | Country | ZIP   | Card Number    | Expiry | CVV |
      | John       | Doe       | 123 Test St    | Sydney    | NSW   | Australia| 2000 | 1234567890123456| 12/25  | 123 |
    And the user clicks start trial
    Then the user should see an error message "Invalid payment information"

  @edge_case @special_characters
  Scenario: Registration with special characters in organization name
    Given the user clicks on the registration button
    When the user enters a valid email address "testuser@example.com"
    And the user clicks continue on the email page
    And the user fills in personal information:
      | First Name | Last Name | Password |
      | John       | Doe       | Test123! |
    And the user clicks continue on the personal information page
    And the user fills in organization details:
      | Organization Name        | Organization Size |
      | Test & Co. (Pty) Ltd.    | 1-75             |
    And the user selects "Architecture" as the industry
    And the user selects "Australia" as the data storage region
    And the user clicks continue on the organization page
    And the user fills in billing information:
      | First Name | Last Name | Address        | City      | State | Country | ZIP   | Card Number    | Expiry | CVV |
      | John       | Doe       | 123 Test St    | Sydney    | NSW   | Australia| 2000 | 4242424242424242| 12/25  | 123 |
    And the user clicks start trial
    Then the user should be successfully registered
    And the organization name should be accepted with special characters

  @performance @load_testing
  Scenario: Registration performance under normal load
    Given the application is accessible
    And the user is on the login page
    When the user performs registration with valid data
    Then the registration should complete within 30 seconds
    And all page transitions should be smooth
    And no timeout errors should occur

  @integration @email_verification
  Scenario: Email verification after registration
    Given the user has successfully registered with email "testuser@example.com"
    When the user checks their email inbox
    Then the user should receive a verification email
    And the email should contain a verification link
    And the user should be able to click the verification link
    And the account should be activated successfully
