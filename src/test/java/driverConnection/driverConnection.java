package driverConnection;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class driverConnection {
	

public static WebDriver getDriver(String url) {
	System.setProperty("webdriver.chrome.driver",
			"C:\\Users\\nikit\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	// String url = "https://www.facebook.com/";
	driver.manage().window().maximize();
	driver.get(url);
	return driver;
}
}