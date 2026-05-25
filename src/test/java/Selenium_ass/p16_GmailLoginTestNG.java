package Selenium_ass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class p16_GmailLoginTestNG {
	WebDriver driver;

    @BeforeTest
    public void setUp() {
        // Set path to your ChromeDriver executable
        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://mail.google.com/");
    }

    @Test
    public void testLogin() throws InterruptedException {
        // Enter email
        WebElement emailField = driver.findElement(By.id("identifierId"));
        emailField.sendKeys("your_email_here");

        driver.findElement(By.id("identifierNext")).click();

        // Wait briefly (better to use WebDriverWait in real tests)
        Thread.sleep(2000);

        // Enter password
        WebElement passwordField = driver.findElement(By.name("password"));
        passwordField.sendKeys("your_password_here");
        driver.findElement(By.id("passwordNext")).click();

        // Wait briefly
        Thread.sleep(3000);

        // Assertion: check if inbox loaded
        String pageTitle = driver.getTitle();
        Assert.assertTrue(pageTitle.contains("Gmail"), "Login failed - Inbox not loaded");
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }
}
