package Selenium_ass;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import driverConnection.driverConnection;
import junit.framework.Assert;
public class p12FacebookLoginTest {
	 WebDriver driver;

	    @Before
	    public void setUp() {

			String url = "https://www.facebook.com/";
			WebDriver driver = driverConnection.getDriver(url);
			driver.manage().window().maximize();
			
	    }
			 @Test
			    public void testLogin() {
			        // Enter email/phone
			        WebElement emailField = driver.findElement(By.id("email"));
			        emailField.sendKeys("your_email_here");

			        // Enter password
			        WebElement passwordField = driver.findElement(By.id("pass"));
			        passwordField.sendKeys("your_password_here");

			        // Click login button
			        WebElement loginButton = driver.findElement(By.name("login"));
			        loginButton.click();

			        // Assertion example: check page title or some element after login
			        String expectedTitle = "Facebook";
			        String actualTitle = driver.getTitle();
			        Assert.assertTrue("Login failed - title mismatch", actualTitle.contains(expectedTitle));
			    }	
			 @After
			    public void tearDown() {
			        driver.quit();
			    }
			
}
