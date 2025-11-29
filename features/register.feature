Feature: Registration

Background: user in register page

Scenario:  register with valid information 
When he register with valid "fuser" and "luser" and "Addres" and "city" and "state" and "123123" and "1234567897" and "12345678654" and "ustuser1" and "Pass@123"
Then he reaches to the home page

Scenario: register with exist information
When he login with exist "fuser" and "luser" and "Addres" and "city" and "state" and "123123" and "1234567897" and "12345678654" and "ustuser1" and "Pass@123"
Then he get a message1 as "Invalid information"