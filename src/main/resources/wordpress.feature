Feature: Wordpress Website Testing

  Scenario: HomePage Title Verification
    Given Navigate To Home_Page
    When The Page is loaded
    Then validate the title of Home_Page

  Scenario: Click on WordPress Button
    Given Navigate To Home_Page
    When The Page is loaded
    Then Click on WordPress Option

  Scenario: Verification of text "Get WordPress"
    Given I am on Download page
    When The Page is loaded
    Then Verify the text "Get WordPress" is displayed

  Scenario: Click on "Community" and "Photo Directory"
    Given I am on Download page
    When I click on Community and Photo Directory
    Then I Should Navigate to photos page

  Scenario: Searching an item and verifying displayed photo
    Given I am on Photos page
    When I search an item
    Then Verify the displayed photo
