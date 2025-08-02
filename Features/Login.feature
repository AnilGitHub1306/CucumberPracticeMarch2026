Feature: Login

Background: Common steps for all scenarios
	Given User launch the browser
	When user navigate to the url "https://www.saucedemo.com/v1/"

@Smoke
Scenario: Verify that the login functionality with the valid credentials
	And User enter the valid username "standard_user"
	And User enter the valid password "secret_sauce"
	And User click on login button
	Then Page title should be "Swag Labs"
	And User click on menu button
	And User click on logout button
	Then Page title should be "Swag Labs" 
	And User close the browser

#
#Scenario Outline: Verify that the successful login with the different valid credentials
#	And User enter the valid username "<userName>"
#	And User enter the valid password "<password>"
#	And User click on login button
#	Then Page title should be "Swag Labs"
#	And User click on menu button
#	And User click on logout button
#	Then Page title should be "Swag Labs" 
#	And User close the browser
#Examples:
#	|userName|password|
#	|standard_user|secret_sauce|
#	|problem_user|secret_sauce|
#	|performance_glitch_user|secret_sauce|

#Scenario: Verify that the user should not be login with valide usename and invalid password
#	And User enter the valid username "standard_user"
#	And User enter the valid password "abc"
#	And User click on login button
#	Then Error massage should be dispalyed as "Epic sadface: Username and password do not match any user in this service"
#	And User close the browser
	
#Scenario: Verify that the user should not be login with invalide usename and valid password
#	And User enter the valid username "abc"
#	And User enter the valid password "secret_sauce"
#	And User click on login button
#	Then Error massage should be dispalyed as "Epic sadface: Username and password do not match any user in this service"
#	And User close the browser
#
#
#Scenario: Verify that the user should not be login with invalide usename and invalid password
#	And User enter the valid username "abc"
#	And User enter the valid password "abc"
#	And User click on login button
#	Then Error massage should be dispalyed as "Epic sadface: Username and password do not match any user in this service"
#	And User close the browser
#
#
#Scenario: Verify that the user should not be login with lockout usename and valid password
#	And User enter the valid username "locked_out_user"
#	And User enter the valid password "secret_sauce"
#	And User click on login button
#	Then Error massage should be dispalyed as "Epic sadface: Sorry, this user has been locked out."
#	And User close the browser
#	
#
#Scenario: Verify that the user should not be login with empty usename and empty password
#	And User click on login button
#	Then Error massage should be dispalyed as "Epic sadface: Username is required"
#	And User close the browser
	