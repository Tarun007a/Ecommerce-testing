package tests;

import base.BaseClass;
import pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

//public class LoginTest extends BaseClass {
//
//    @Test
//    public void loginUserTest() {
//
//        HomePage home = new HomePage(driver);
//        home.clickSignupLogin();
//
//        LoginPage login = new LoginPage(driver);
//
//        login.login("user@1", "pass1");
//
//        Assert.assertTrue(login.isLoginSuccessful(),
//                "Login failed");
//    }
// }


public class LoginTest extends BaseClass {

	@Test
	public void loginUser2Test(){

	    driver.get("https://automationexercise.com/login");

	    LoginPage loginPage = new LoginPage(driver);
	    loginPage.login("emaill2@gmail.com", "passwordd2");

	    Assert.assertTrue(driver.getCurrentUrl().contains("automationexercise"),
	            "Login failed");
	}

}
