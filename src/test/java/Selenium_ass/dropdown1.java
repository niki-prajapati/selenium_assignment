package Selenium_ass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import driverConnection.driverConnection;

public class dropdown1 {
	public static void main(String[] args) {
		 String url = "https://demo.automationtesting.in/Register.html";
		 WebDriver driver= driverConnection.getDriver(url);
		 WebElement dropdown = driver.findElement(By.id("Skills"));
		 Select s = new Select(dropdown);
			s.selectByIndex(3);
	}
}
