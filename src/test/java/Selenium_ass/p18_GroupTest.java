package Selenium_ass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class p18_GroupTest {
	 WebDriver driver;

	    @BeforeClass
	    public void setUp() {
	        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.facebook.com/");
	    }

	    @Test(groups = { "smoke" })
	    public void testTitle() {
	        String title = driver.getTitle();
	        Assert.assertTrue(title.contains("Facebook"), "Title does not contain Facebook");
	    }

	    @Test(groups = { "regression" })
	    public void testLoginWithValidCredentials() {
	        WebElement emailField = driver.findElement(By.id("email"));
	        emailField.sendKeys("valid_user@example.com");

	        WebElement passwordField = driver.findElement(By.id("pass"));
	        passwordField.sendKeys("valid_password");

	        driver.findElement(By.name("login")).click();
	        Assert.assertTrue(driver.getTitle().contains("Facebook"), "Login failed with valid credentials");
	    }

	    @Test(groups = { "regression" })
	    public void testLoginWithInvalidCredentials() {
	        driver.get("https://www.facebook.com/");
	        WebElement emailField = driver.findElement(By.id("email"));
	        emailField.sendKeys("invalid_user@example.com");

	        WebElement passwordField = driver.findElement(By.id("pass"));
	        passwordField.sendKeys("wrong_password");

	        driver.findElement(By.name("login")).click();

	        Assert.assertTrue(driver.getTitle().contains("Facebook"), "Login page should remain for invalid credentials");
	    }

	    @AfterClass
	    public void tearDown() {
	        driver.quit();
	    }
	}

