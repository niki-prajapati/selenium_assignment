package Selenium_ass;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import driverConnection.driverConnection;
import junit.framework.Assert;

public class p13GmaiLoginTest {
	WebDriver driver;

    @Before
    public void setUp() {
        // Set path to your ChromeDriver executable
      //  System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
       // driver = new ChromeDriver();
    	String url = "https://mail.google.com/";
    	WebDriver driver= driverConnection.getDriver(url);
        driver.manage().window().maximize();
       // driver.get("https://mail.google.com/");
    }

    @Test
    public void testLogin() {
        // Enter email
        WebElement emailField = driver.findElement(By.id("identifierId"));
        emailField.sendKeys("your_email_here");

        driver.findElement(By.id("identifierNext")).click();

        // Wait briefly (replace with WebDriverWait in real tests)
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        
        // Enter password
        WebElement passwordField = driver.findElement(By.name("password"));
        passwordField.sendKeys("your_password_here");

        driver.findElement(By.id("passwordNext")).click();

        // Wait briefly
        try { Thread.sleep(3000); } catch (InterruptedException e) {}

        // Assertion: check if inbox loaded
        String pageTitle = driver.getTitle();
        Assert.assertTrue("Login failed - Inbox not loaded", pageTitle.contains("Gmail"));
    }

    @After
    public void tearDown() {
        driver.quit();
    }}
