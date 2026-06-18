Feature: Login to Orange HRMS application

Scenario Outline: login with credentials
Given user is on HRMS login page
When user enters username as "<username>" and "<password>"
Then user login validation is "<result>"

Examples:
|username|password|result|
|Admin|admin123|pass|
|admin|test123|fail|