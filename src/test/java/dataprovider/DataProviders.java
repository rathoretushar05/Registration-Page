package dataprovider;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "registrationData")
    public Object[][] getRegistrationData() {
        return new Object[][] {
            {"name", "tsr001@yopmail.com","organization","Test@1234","India","+9199999999","Delhi"}
        };
    } 
    
    @DataProvider(name = "invalidEmailData")
    public Object[][] getInvalidEmailData() {
        return new Object[][] {
            {"name", "INVALID_EMAIL","organization","Test@1234"}
        };
    }

    @DataProvider(name="passwordMismatchData")
    public Object[][] getPasswordMismatchData() {
        return new Object[][] {
            {"name", "tsr001@gmail.com","organization","INVALID_PASSWORD"}
        };
    }

    @DataProvider(name="InvalidPhoneNumberData")
    public Object[][] getInvalidPhoneNumberData() {
        return new Object[][] {
            {"name", "tsr001@gmail.com","organization","Test@1234","India","12345","Delhi"}
        };
    }
}
