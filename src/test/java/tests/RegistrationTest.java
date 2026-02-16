package tests;

import base.BaseClass;
import pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseClass {

	@Test
	public void registerUser2Test(){

	    driver.get("https://automationexercise.com/login");

	    LoginPage loginPage = new LoginPage(driver);
	    loginPage.signup("userr2", "emaill2@gmail.com");

	    SignupPage signupPage = new SignupPage(driver);
	    signupPage.completeRegistration("passwordd2");

	    Assert.assertTrue(driver.getCurrentUrl().contains("account_created"),
	            "Account creation failed");
	}


}
