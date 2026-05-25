package Selenium_ass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class p19_dataProvider {
	 WebDriver driver;

	    @BeforeClass
	    public void setUp() {
	    
	        System.setProperty("webdriver.chrome.driver", "C:\\Users\\nikit\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	    }

	    // DataProvider supplies multiple sets of login data
	    @DataProvider(name = "loginData")
	    public Object[][] getLoginData() {
	        return new Object[][] {
	            { "testuser1@example.com", "password1" },
	            { "testuser2@example.com", "password2" },
	            { "testuser3@example.com", "password3" }
	        };
	    }

	    @Test(dataProvider = "loginData")
	    public void testLogin(String username, String password) throws InterruptedException {
	        driver.get("https://www.facebook.com/");

	        
	        WebElement emailField = driver.findElement(By.id("email"));
	        emailField.sendKeys(username);
	        
	        
	        WebElement passwordField = driver.findElement(By.id("pass"));
	        passwordField.sendKeys(password);

	        
	        WebElement loginButton = driver.findElement(By.name("login"));
	        loginButton.click();

	        
	        Thread.sleep(2000);

	        
	        String actualTitle = driver.getTitle();
	        Assert.assertTrue(actualTitle.contains("Facebook"), "Login failed for user: " + username);
	    }

	    @AfterClass
	    public void tearDown() {
	        driver.quit();
	    }
	}

