package Selenium_ass;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import driverConnection.driverConnection;
public class radiobutton {
	public static void main(String[] args) throws InterruptedException {
		 // Initiate Chrome browser
       // ChromeOptions options = new ChromeOptions();
     //   WebDriver driver = new ChromeDriver(options);
		String url = "https://demo.automationtesting.in/Register.html";
		WebDriver driver = driverConnection.getDriver(url);
        // Maximize the browser
        driver.manage().window().maximize();
 
        // Put an Implicit wait and launch URL
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://demo.automationtesting.in/Register.html");
 
        // Find locator of all Radio Buttons
        List<WebElement> Radio_Options = driver.findElements(By.xpath("//*[@name='radiooptions']"));
 
        // Find no of Radio Buttons available and print their values
        int radioSize = Radio_Options.size();
        System.out.println("No Of Radio Button Options :" + radioSize);
 
        Thread.sleep(5000);
 
        for (int i= 0; i< radioSize; i++) {
            System.out.println("Name of Radio Button :"+ Radio_Options.get(i).getAttribute("Value"));
            Radio_Options.get(i).click();
            System.out.println("Radio Button Option "+ (i+1) +" is selected");
        }
        driver.quit()  ;
	}
}
