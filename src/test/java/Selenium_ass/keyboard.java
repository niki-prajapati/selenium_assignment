package Selenium_ass;

import org.openqa.selenium.WebDriver;

import driverConnection.driverConnection;

public class keyboard {
	public static void main(String[] args) {
		String url ="https://demo.automationtesting.in/Register.html ";
		WebDriver driver = driverConnection.getDriver(url);
	}
}
