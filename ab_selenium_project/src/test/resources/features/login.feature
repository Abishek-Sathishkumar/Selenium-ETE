Feature: Login Functionality

Scenario: Valid Login
  Given User launches SauceDemo application
  When User enters valid credentials
  And User clicks login button
  Then User should navigate to products page