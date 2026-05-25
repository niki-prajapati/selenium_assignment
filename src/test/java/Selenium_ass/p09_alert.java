package Selenium_ass;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import driverConnection.driverConnection;

public class p09_alert {
		public static void main(String[] args) throws InterruptedException {
			String url ="https://demo.automationtesting.in/Alerts.html ";
			WebDriver driver = driverConnection.getDriver(url);
			
			WebElement btn1 = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[2]/a"));
			btn1.click();
			WebElement btn2 = driver.findElement(By.className("btn btn-primary"));
			btn2.click();
			Thread.sleep(5000);
			Alert alert = driver.switchTo().alert();
			System.out.println("Alert says: " + alert.getText());
				Thread.sleep(2000);
				alert.accept();
				
				driver.findElement(By.xpath("//a[contains(text(),'Alert with OK & Cancel')]")).click();
				driver.findElement(By.xpath("//button[@onclick='confirmbox()']")).click();
			
	
}
}
