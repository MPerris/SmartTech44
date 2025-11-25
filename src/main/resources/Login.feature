@Smoke @functional @Regression
Feature: Login function test

@STC-25 @STC-16 @STC-27 @STC-29 @STC-32 @STC-34 @STC-37

Scenario Outline: As a smarttech online banking user, I will check Login function with valid & invalid credential
Given  Open browser
And    Go to application login page
When   Put user "<User>"
And    Put pass "<Pass>"
And    Click login button
Then   Check login pass or failed

Examples:
|User    | Pass       |
|Batch44 | student123@|
|Mary    | Student    |
|Batch44 | wrongpass  |
|Batch   | student123@|
|        |            |
|        | student123@|
|Batch44 |            |
