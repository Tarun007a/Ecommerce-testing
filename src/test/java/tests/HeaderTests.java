package tests;

import base.BaseClass;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

public class HeaderTests extends BaseClass {

    WebDriverWait wait;

    @BeforeMethod
    public void initWait(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void verifyHomeLink(){

        driver.findElement(By.cssSelector("a[href='/']")).click();
        wait.until(ExpectedConditions.urlContains("automationexercise"));
        Assert.assertTrue(driver.getCurrentUrl().contains("automationexercise"));
    }

    @Test
    public void verifyProductsLink(){

        driver.findElement(By.cssSelector("a[href='/products']")).click();
        wait.until(ExpectedConditions.urlContains("products"));
        Assert.assertTrue(driver.getCurrentUrl().contains("products"));
    }

    @Test
    public void verifyCartLink(){

        driver.findElement(By.cssSelector("a[href='/view_cart']")).click();
        wait.until(ExpectedConditions.urlContains("view_cart"));
        Assert.assertTrue(driver.getCurrentUrl().contains("view_cart"));
    }

    @Test
    public void verifySignupLoginLink(){

        driver.findElement(By.cssSelector("a[href='/login']")).click();
        wait.until(ExpectedConditions.urlContains("login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }

    @Test
    public void verifyApiTestingLink(){

        driver.findElement(By.cssSelector("a[href='/api_list']")).click();
        wait.until(ExpectedConditions.urlContains("api_list"));
        Assert.assertTrue(driver.getCurrentUrl().contains("api_list"));
    }

    @Test
    public void verifyContactUsLink(){

        driver.findElement(By.cssSelector("a[href='/contact_us']")).click();
        wait.until(ExpectedConditions.urlContains("contact_us"));
        Assert.assertTrue(driver.getCurrentUrl().contains("contact_us"));
    }
}
