package Selenium_ass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class p15_FacebookLoginTestNG {
	
	WebDriver driver;

    @BeforeClass
    public void setUp() {
        // Set path to your ChromeDriver executable
        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
    }

    @Test
    public void testLogin() {
        // Enter email
        WebElement emailField = driver.findElement(By.id("email"));
        emailField.sendKeys("your_email_here");

        // Enter password
        WebElement passwordField = driver.findElement(By.id("pass"));
        passwordField.sendKeys("your_password_here");

        // Click login
        WebElement loginButton = driver.findElement(By.name("login"));
        loginButton.click();
        // Assertion: check page title contains "Facebook"
        String actualTitle = driver.getTitle();
        Assert.assertTrue(actualTitle.contains("Facebook"), "Login failed - Title mismatch");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}


