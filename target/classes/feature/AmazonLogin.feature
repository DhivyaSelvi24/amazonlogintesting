Feature:  Amazon login screen functionality
As a registered Amazon user
I want to log in with valid credentials
so that I can access and purchase products

Background:
Given User is on the login page

@PasswordLogin_TC_001 @Smoke @Positive
Scenario: Successful login with valid credentials
Given Launch "Chrome" Browser
And open URL "https://www.amazon.in/"
When verify the Amazon landing screen
And I will click on the search field
And I will search as "iPhone"
And I will hover on Hello sign_in
And I will click signIn button
And I enter a registered email address "test@gmail.com"
And I click Continue Button
And I enter a valid password "testpassword"
Then I should redirected to the Amazon home page
And my account name should be on the top right corner

@OTPLogin_TC_002 @Regression @Positive
Scenario: Successful OTP verification through mobile number
Given Launch "Chrome" Browser
And open URL "https://www.amazon.in/"
When verify the Amazon landing screen
And I enter the registered mobile number "7550206367"
And I click Continue Button
And I click the send OTP button "25846"
And I receive the OTP to my registered mobile number
And I enter the OTP in otp input field
And I click continue
Then I should redirected to the Amazon home page
And my account name should be visible on the top right corner

