	package pages;
	
	import org.openqa.selenium.*;
	import org.openqa.selenium.support.*;
	import java.util.List;
	
	public class HeaderComponent {
	
	    WebDriver driver;
	
	    public HeaderComponent(WebDriver driver){
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	
	    @FindBy(css = ".shop-menu ul li a")
	    List<WebElement> headerLinks;
	
	    public void clickAllHeaderLinks(){

	        List<WebElement> links =
	                driver.findElements(By.cssSelector(".shop-menu ul li a"));

	        for(int i = 0; i < links.size(); i++){

	            links = driver.findElements(By.cssSelector(".shop-menu ul li a"));

	            WebElement element = links.get(i);

	            String url = element.getAttribute("href");

	            // Open in new tab using JS
	            ((JavascriptExecutor)driver)
	                    .executeScript("window.open(arguments[0])", url);

	            // Switch to new tab
	            for(String tab : driver.getWindowHandles()){
	                driver.switchTo().window(tab);
	            }

	            System.out.println("Opened: " + driver.getCurrentUrl());

	            driver.close(); // close new tab

	            // Switch back to main tab
	            driver.switchTo().window(
	                    driver.getWindowHandles().iterator().next()
	            );
	        }
	    }

	}
