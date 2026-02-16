package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class SignupPage {

    WebDriver driver;
    WebDriverWait wait;

    public SignupPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "id_gender1")
    WebElement mrTitle;

    @FindBy(css = "input[data-qa='password']")
    WebElement password;

    @FindBy(css = "select[data-qa='days']")
    WebElement day;

    @FindBy(css = "select[data-qa='months']")
    WebElement month;

    @FindBy(css = "select[data-qa='years']")
    WebElement year;

    @FindBy(css = "input[data-qa='first_name']")
    WebElement firstName;

    @FindBy(css = "input[data-qa='last_name']")
    WebElement lastName;

    @FindBy(css = "input[data-qa='address']")
    WebElement address;

    @FindBy(css = "input[data-qa='state']")
    WebElement state;

    @FindBy(css = "input[data-qa='city']")
    WebElement city;

    @FindBy(css = "input[data-qa='zipcode']")
    WebElement zipcode;

    @FindBy(css = "input[data-qa='mobile_number']")
    WebElement mobileNumber;

    @FindBy(css = "button[data-qa='create-account']")
    WebElement createAccountBtn;

    public void completeRegistration(String passwordValue){

        wait.until(ExpectedConditions.visibilityOf(password));

        mrTitle.click();
        password.sendKeys(passwordValue);

        new Select(day).selectByValue("1");
        new Select(month).selectByValue("1");
        new Select(year).selectByValue("2000");

        firstName.sendKeys("userr1");
        lastName.sendKeys("test");
        address.sendKeys("Test Address");
        state.sendKeys("State");
        city.sendKeys("City");
        zipcode.sendKeys("123456");
        mobileNumber.sendKeys("9999999999");

        createAccountBtn.click();
    }
}

