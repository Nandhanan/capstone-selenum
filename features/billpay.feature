Feature: Billpay

Background: user in billpay page

Scenario:  pay with valid AC/NO 
When he pay with valid "payname" and "Addres" and "city" and "state" and "123123" and "1234567897" and "13566" and "100"
Then he navicates to succes page

Scenario: register with invalid information
When he login with invalid "payname" and "Addres" and "city" and "state" and "123123" and "1234567897" and "0aa010" and "100" 
Then he get a message as "Invalid"