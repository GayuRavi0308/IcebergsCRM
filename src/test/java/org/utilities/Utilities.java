package org.utilities;


	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;

import io.github.bonigarcia.wdm.WebDriverManager;

	public class Utilities {
	    protected static WebDriver driver;
	    protected static WebDriverWait wait;
	   

	    public void click(By locator) {
	        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	    }

	    public void type(By locator, String text) {
	        WebElement element =
	                wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	        element.clear();
	        element.sendKeys(text);
	    }

	    public String getText(By locator) {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator))
	                .getText();
	    }

	    public boolean isDisplayed(By locator) {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator))
	                .isDisplayed();
	    }


	    public void navigateTo(String url) {
	        driver.navigate().to(url);
	    }

	    public void refreshPage() {
	        driver.navigate().refresh();
	    }

	    public String getTitle() {
	        return driver.getTitle();
	    }

	    public WebDriver getDriver() {
	        return driver;
	    }
	    
        public void Wait() throws InterruptedException {
    		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
 		}
	
	
	
	}
