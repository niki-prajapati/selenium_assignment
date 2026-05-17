package Selenium_ass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import driverConnection.driverConnection;

public class Link_text {
	public static void main(String[] args) {
		String url = "https://www.facebook.com/";
		WebDriver driver = driverConnection.getDriver(url);
		
		
		driver.findElement(By.linkText("Create new account")).click();

		List<WebElement> links = driver.findElements(By.partialLinkText("Create"));
		for (WebElement link : links) {
			System.out.println(link.getText());
		}
		links.get(1).click();
	}
}
