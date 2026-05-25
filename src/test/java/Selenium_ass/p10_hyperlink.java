package Selenium_ass;

import java.time.chrono.MinguoChronology;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import driverConnection.driverConnection;

public class p10_hyperlink {
		public static void main(String[] args) {
			String url ="https://qavbox.github.io/demo/webtable/";
			WebDriver driver = driverConnection.getDriver(url);
			driver.manage().window().maximize();
			 List<WebElement> links = driver.findElements(By.tagName("a"));

		       
		        System.out.println("Total hyperlinks on this page: " + links.size());

		        for (WebElement link : links) {
		            System.out.println("Link Text: " + link.getText() + " | URL: " + link.getAttribute("href"));
		        }

		         driver.quit();
		}
}
