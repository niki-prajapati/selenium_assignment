package Selenium_ass;

import java.util.Collection;
import java.util.Arrays;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import junit.framework.Assert;

@RunWith(Parameterized.class)
public class p14_facebookLoginParameter {
	 private String username;
	    private String password;
	    private WebDriver driver;

	    // Constructor to receive parameters
	    public p14_facebookLoginParameter(String username, String password) {
	        this.username = username;
	        this.password = password;
	    }

	    // Define multiple sets of parameters
	    @Parameterized.Parameters
	    public static Collection<Object[]> loginData() {
	        return Arrays.asList(new Object[][] {
	            { "testuser1@example.com", "password1" },
	            { "testuser2@example.com", "password2" },
	            { "testuser3@example.com", "password3" }
	        });
	    }
	        @Before
	        public void setUp() {
	            System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
	            driver = new ChromeDriver();
	            driver.manage().window().maximize();
	            driver.get("https://www.facebook.com/");
	        }

	        @Test
	        public void testLogin() {
	            // Enter email
	            WebElement emailField = driver.findElement(By.id("email"));
	            emailField.sendKeys(username);

	            // Enter password
	            WebElement passwordField = driver.findElement(By.id("pass"));
	            passwordField.sendKeys(password);

	            // Click login
	            WebElement loginButton = driver.findElement(By.name("login"));
	            loginButton.click();

	            // Assertion example: check page title contains "Facebook"
	            String actualTitle = driver.getTitle();
	            Assert.assertTrue("Login failed for user: " + username, actualTitle.contains("Facebook"));
	        }
	        
	        
	        @After
	        public void tearDown() {
	            driver.quit();
	        }
	    }
 
	 

