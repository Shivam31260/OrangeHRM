@OrangeHRM
Feature: OrangeHRM Login Functionality

  Scenario Outline: Login attempts using Excel data
    Given the user launches the Chrome browser
    And navigates to the OrangeHRM login page
    When the user enters credentials from Excel row <rowNum>
    And clicks the login button
    Then <outcome>

    Examples:
      | rowNum | outcome                                               |
      | 1      | error message should be shown                         |
      | 2      | the user should be redirected to the OrangeHRM dashboard |
      

  Scenario Outline: Search for users in Admin module using Excel data
    Given the user is logged into OrangeHRM and on the dashboard
    When the user navigates to the Admin module
    And enters Admin search details from Excel row <rowNum> in "Admin_data"
    And clicks the Search button
    Then matching user records should be displayed based on the criteria

    Examples:
      | rowNum |
      | 1      |
      | 2      |
      
   Scenario Outline: Search for employees in PIM module using Excel data
    Given the user is logged into OrangeHRM and on the dashboard
    When the user navigates to the PIM module
    And enters employee search details from Excel row <rowNum> in "PIM_data"
    And clicks the Search button
    Then matching employee records should be displayed based on the criteria

    Examples:
      | rowNum |
      | 1      |
      
   Scenario: Search leave records with filters
  	Given the user is logged into OrangeHRM and on the dashboard
  	When the user navigates to the Leave tab
  	And selects date range, leave status, leave type, employee name, and sub unit
  	And clicks the Search button
  	Then matching leave records should be displayed if available
  
  
