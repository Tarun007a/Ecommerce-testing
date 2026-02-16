package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // ================= LOGIN SECTION =================

    @FindBy(css = "input[data-qa='login-email']")
    WebElement loginEmail;

    @FindBy(css = "input[data-qa='login-password']")
    WebElement loginPassword;

    @FindBy(css = "button[data-qa='login-button']")
    WebElement loginButton;

    public void login(String email, String password){

        wait.until(ExpectedConditions.visibilityOf(loginEmail));

        loginEmail.clear();
        loginEmail.sendKeys(email);

        loginPassword.clear();
        loginPassword.sendKeys(password);

        loginButton.click();
    }

    public boolean isLoginSuccessful(){
        return driver.getCurrentUrl().contains("automationexercise.com");
    }

    // ================= SIGNUP SECTION =================

    @FindBy(css = "input[data-qa='signup-name']")
    WebElement signupName;

    @FindBy(css = "input[data-qa='signup-email']")
    WebElement signupEmail;

    @FindBy(css = "button[data-qa='signup-button']")
    WebElement signupButton;

    public void signup(String name, String email){

        wait.until(ExpectedConditions.visibilityOf(signupName));

        signupName.clear();
        signupName.sendKeys(name);

        signupEmail.clear();
        signupEmail.sendKeys(email);

        signupButton.click();

        wait.until(ExpectedConditions.urlContains("signup"));
    }
}
