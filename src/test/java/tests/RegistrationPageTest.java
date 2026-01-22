package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import dataprovider.DataProviders;
import pages.RegistrationPage;

public class RegistrationPageTest extends BaseTest {

    private RegistrationPage registrationPage;

    @BeforeMethod
    public void initPage() {
        registrationPage = new RegistrationPage(driver);
    }
    
    @Test(priority=1,testName="Verify successful registration with valid data", dataProvider="registrationData", dataProviderClass=DataProviders.class)
    public void validRegistrationTest(String name, String email, String orgName, String password, String country, String phoneNumber, String state) {
        registrationPage
            .enterName(name)
            .enterEmail(email)
            .enterOrgName(orgName)
            .enterPassword(password)
            .checkTermsAndConditions()
            .clickContinue()
            .selectCountry(country)
            .enterPhoneNumber(phoneNumber)
            .enterState(state)
            .checkSignUp()
            .clickRegisterButton();  
        
        Assert.assertTrue(registrationPage.isRegistrationSuccessful(), "Registration was not successful");
    }

    @Test(priority=2,testName="verify User Already Exists Error Message", dataProvider="registrationData", dataProviderClass=DataProviders.class)
    public void verifyUserAlreadyExistsErrorMessage(String name, String email, String orgName, String password, String country, String phoneNumber, String state) {
        registrationPage
            .enterName(name)
            .enterEmail(email)
            .enterOrgName(orgName)
            .enterPassword(password)
            .checkTermsAndConditions()
            .clickContinue()
            .selectCountry(country)
            .enterPhoneNumber(phoneNumber)
            .enterState(state)
            .checkSignUp()
            .clickRegisterButton();  
        
        Assert.assertEquals(registrationPage.getUserExistsError(), "The User has been already registered through this Email Id");
    }

    @Test(priority=3,testName="Verify error message for invalid email format", dataProvider="invalidEmailData", dataProviderClass=DataProviders.class)
    public void verifyErrorMessageForInvalidEmailFormat(String name, String email, String orgName, String password) {
        registrationPage
            .enterName(name)
            .enterEmail(email)
            .enterOrgName(orgName)
            .enterPassword(password);

        Assert.assertEquals(registrationPage.getInvalidEmailError(), "Enter a valid email to continue");
    }

    @Test(priority=4,testName="Verify error message for password mismatch", dataProvider="passwordMismatchData", dataProviderClass=DataProviders.class)
    public void verifyErrorMessageForPasswordMismatch(String name, String email, String orgName, String password) {
        registrationPage
            .enterName(name)
            .enterEmail(email)
            .enterOrgName(orgName)
            .enterPassword(password)
            .checkTermsAndConditions()
            .clickContinue();
        
        String actualError = registrationPage.getPasswordMismatchError();
        Assert.assertTrue(actualError.contains("Password must be 8") && actualError.contains("20 chars and include uppercase, lowercase, number"), 
            "Expected password error message is different from actual");
    }

    @Test(priority=5,testName="Verify Terms and Conditions must be accepted")
    public void verifyTermsAndConditionsMustBeAccepted() {
        registrationPage
            .enterName("Test User")
            .enterEmail("tsr9099.com")
            .enterOrgName("Test Org")
            .enterPassword("Test@123");
            // Not checking terms and conditions
        
        Assert.assertTrue(registrationPage.checkContinueButtonDisabled(), "Continue button is not disabled when Terms and Conditions are not accepted");
    }  
    
    @Test(priority=6,testName="Verify Phone Number Validation Test", dataProvider="InvalidPhoneNumberData", dataProviderClass=DataProviders.class)
    public void phoneNumberValidationTest(String name, String email, String orgName, String password, String country, String phoneNumber, String state) {
        registrationPage
            .enterName(name)
            .enterEmail(email)
            .enterOrgName(orgName)
            .enterPassword(password)
            .checkTermsAndConditions()
            .clickContinue()
            .selectCountry(country)
            .enterPhoneNumber(phoneNumber) 
            .enterState(state)
            .checkSignUp()
            .clickRegisterButton();  
        
        Assert.assertEquals(registrationPage.getPhoneNumberError(), "Please enter a valid contact number");
    }

    @Test(priority=7,testName="Verify error message for empty phone number field")
    public void verifyErrorMessageForEmptyPhoneNumberField() {
        registrationPage
            .enterName("Hello")
            .enterEmail("tsr9099@gmail.com")
            .enterOrgName("Test")
            .enterPassword("Test@1234")
            .checkTermsAndConditions()
            .clickContinue()
            .clickRegisterButton();  
        
        Assert.assertEquals(registrationPage.getEmptyPhoneNumberError(), "Please enter contact number");
    }

    @Test(priority=8,testName="Verify empty field errors")
    public void verifyEmptyFieldErrors() {
        registrationPage
                .checkTermsAndConditions()
                .enterEmail("tsr0998@gmail.com")
                .enterPassword("Test@1234")
                .clickContinue();

        Assert.assertEquals(registrationPage.getEmptyNameError(), "Name is required");

        registrationPage
                .enterName("Test User")
                .clickContinue();
        
        Assert.assertEquals(registrationPage.getEmptyOrgError(), "Organization name is required");

        registrationPage
                .enterOrgName("Test Org")
                .clickContinue();

        Assert.assertTrue(registrationPage.isSignUpButtonDisplayed(), "Sign Up section is not displayed after filling all required fields");
                
    }
}
