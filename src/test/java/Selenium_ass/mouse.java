package Selenium_ass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import driverConnection.driverConnection;

public class mouse {
	public static void main(String[] args) throws InterruptedException {
		String url ="https://demo.automationtesting.in/Register.html ";
		WebDriver driver = driverConnection.getDriver(url);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		//WebElement widgets = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("//*[@id=\"header\"]/nav/div/div[2]/ul/li[5]/a")));
		WebElement widgets = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"header\"]/nav/div/div[2]/ul/li[5]/a")));
		System.out.println("done");
		Actions builder = new Actions(driver);
		builder.moveToElement(widgets).build().perform();
		Thread.sleep(5000);

		driver.quit();
		
		

	}

}
