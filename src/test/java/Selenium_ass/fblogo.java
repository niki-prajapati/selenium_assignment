package Selenium_ass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import driverConnection.driverConnection;

public class fblogo {
	public static void main(String[] args) {
		String url = "https://www.facebook.com/";
		WebDriver driver = driverConnection.getDriver(url);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 try {
	            
	            WebElement facebook = driver.findElement(By.className("fb_logo img sp_6jxgql sx_df432d"));
	            facebook.click();
	            System.out.println("facebook logo clicked successfully.");
	        } catch (Exception e) {
	            System.out.println("facebook logo not found or could not be clicked.");
	        } finally {
	            
	            driver.quit();

	}
	}
}