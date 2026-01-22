package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.WaitUtil;

public class RegistrationPage {
    private WebDriver driver;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(id="username")
    private WebElement nameField;

    @FindBy(id="user-email")
    private WebElement emailField;

    @FindBy(id="organisation-name")
    private WebElement orgNameField;

    @FindBy(id="id_password1")
    private WebElement passwordField;

    @FindBy(id="terms")
    private WebElement termsCheckbox;

    @FindBy(id="continueBtn")
    private WebElement continueButton;

    @FindBy(xpath="(//span[@class='selection'])[1]")
    private WebElement countryDropdown;

    @FindBy(className="select2-search__field")
    private WebElement countryField;

    @FindBy(id="phone")
    private WebElement phoneNumberField;

    @FindBy(xpath="(//span[@class='selection'])[2]")
    private WebElement stateDropdown;

    @FindBy(className="select2-search__field")
    private WebElement stateField;

    @FindBy(id="smsOptIn")
    private WebElement signUpCheckbox;

    @FindBy(id="register_button")
    private WebElement registerButton;

    @FindBy(className="welcome-title")
    private WebElement successMessage;

    @FindBy(id="email-error")
    private WebElement invalidEmailError;

    @FindBy(id="password-error")
    private WebElement passwordMismatchError;

    @FindBy(id="phone-error")
    private WebElement phoneNumberError;

    @FindBy(id="phone-error")
    private WebElement emptyPhoneNumberError;

    @FindBy(id="username-error")
    private WebElement emptyNameError;

    @FindBy(id="organization-error")
    private WebElement emptyOrgError;

    @FindBy(id="user-error")
    private WebElement userExistsError;

    public RegistrationPage enterName(String name) {
        WaitUtil.waitForElementToBeVisible(driver, nameField);
        nameField.sendKeys(name);
        return this;
    }

    public RegistrationPage enterEmail(String email) {
        WaitUtil.waitForElementToBeVisible(driver, emailField);
        emailField.sendKeys(email);
        return this;
    }

    public RegistrationPage enterOrgName(String orgName) {
        WaitUtil.waitForElementToBeVisible(driver, orgNameField);
        orgNameField.sendKeys(orgName);
        return this;
    }

    public RegistrationPage enterPassword(String password) {
        WaitUtil.waitForElementToBeVisible(driver, passwordField);
        passwordField.sendKeys(password);
        return this;
    }

    public RegistrationPage checkTermsAndConditions() {
        WaitUtil.waitForElementToBeClickable(driver, termsCheckbox);
        termsCheckbox.click();
        return this;
    }

    public RegistrationPage clickContinue() {
        WaitUtil.waitForElementToBeClickable(driver, continueButton);
        continueButton.click();
        return this;
    }

    public RegistrationPage selectCountry(String country) {
        WaitUtil.waitForElementToBeClickable(driver, countryDropdown);
        try {Thread.sleep(500);} catch (InterruptedException e) {e.printStackTrace();}
        countryDropdown.click();
        countryField.sendKeys(country);
        countryField.sendKeys(Keys.ENTER);
        return this;
    }

    public RegistrationPage enterPhoneNumber(String phoneNumber) {
        WaitUtil.waitForElementToBeClickable(driver, phoneNumberField);
        phoneNumberField.sendKeys(phoneNumber);
        return this;
    }

    public RegistrationPage enterState(String state) {
        WaitUtil.waitForElementToBeClickable(driver, stateDropdown);
        try {Thread.sleep(500);} catch (InterruptedException e) {e.printStackTrace();}
        stateDropdown.click();
        stateField.sendKeys(state);
        stateField.sendKeys(Keys.ENTER);
        return this;
    }

    public RegistrationPage checkSignUp() {
        WaitUtil.waitForElementToBeClickable(driver, signUpCheckbox);
        signUpCheckbox.click();
        return this;
    }

    public RegistrationPage clickRegisterButton() {
        WaitUtil.waitForElementToBeClickable(driver, registerButton);
        registerButton.click();
        return this;
    }

    public boolean isRegistrationSuccessful() {
        try {
            WaitUtil.waitForElementToBeVisible(driver, successMessage);
            return true;
        } catch (Exception e) {
            return false;
        }
    } 

    public String getInvalidEmailError() {
        WaitUtil.waitForElementToBeVisible(driver, invalidEmailError);
        return invalidEmailError.getText();
        
    }

    public String getPasswordMismatchError() {
        
        WaitUtil.waitForElementToBeVisible(driver, passwordMismatchError);
        return passwordMismatchError.getText();
    }

    public String getPhoneNumberError() {
        
        WaitUtil.waitForElementToBeVisible(driver, phoneNumberError);
        return phoneNumberError.getText();
    }

    public boolean checkContinueButtonDisabled() {
        return continueButton.getAttribute("class").contains("disabled");
    }

    public String getEmptyPhoneNumberError() {
        WaitUtil.waitForElementToBeVisible(driver, emptyPhoneNumberError);
        return emptyPhoneNumberError.getText();
    }

    public String getEmptyNameError() {
        WaitUtil.waitForElementToBeVisible(driver, emptyNameError);
        return emptyNameError.getText();
    }

    public String getEmptyOrgError() {
        WaitUtil.waitForElementToBeVisible(driver, emptyOrgError);
        return emptyOrgError.getText();
    }

    public boolean isSignUpButtonDisplayed(){
        try{
            WaitUtil.waitForElementToBeVisible(driver, signUpCheckbox);
            return true;
        } catch (Exception e){
            return false;
        }
    }

    public String getUserExistsError() {
        WaitUtil.waitForElementToBeVisible(driver, userExistsError);
        return userExistsError.getText();
    }
  
}