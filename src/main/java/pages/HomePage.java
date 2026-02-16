package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // ===== Header Login Link =====
    @FindBy(css = "a[href='/login']")
    WebElement signupLoginBtn;

    // ===== Existing Elements =====
    @FindBy(css = ".carousel-inner .btn-success")
    List<WebElement> sliderButtons;

    @FindBy(css = ".category-products .panel-title a")
    List<WebElement> categoryExpand;

    @FindBy(css = ".brands-name ul li a")
    List<WebElement> brandLinks;

    // ===== Login Navigation Method =====
    public void clickSignupLogin() {

        wait.until(ExpectedConditions.elementToBeClickable(signupLoginBtn));
        signupLoginBtn.click();

        wait.until(ExpectedConditions.urlContains("login"));
    }

    // ===== Existing Methods =====
    public void clickSliderButtons(){
        for(WebElement btn : sliderButtons){
            btn.click();
            driver.navigate().back();
        }
    }

    public void expandAllCategories(){
        for(WebElement category : categoryExpand){
            category.click();
        }
    }

    public void clickAllBrands(){
        for(WebElement brand : brandLinks){
            brand.click();
            driver.navigate().back();
        }
    }
}

