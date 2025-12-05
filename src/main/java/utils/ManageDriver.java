package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ManageDriver {
	
	public WebDriver driver;
	
	public WebDriver getDriver(String browser) {	
		if(driver == null) {
			switch (browser.toLowerCase()) {
			case "chrome":
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
				break;
			case "edge":
				WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();
				break;
			case "firefox":
				WebDriverManager.firefoxdriver().setup();
				driver = new FirefoxDriver();
				break;
			default:
				System.out.println("Browser name provided is Invalid");	
			} 
			
			driver.manage().window().maximize();
		}
		
		return driver;
	}
	
	public void quitDriver() {
		driver.quit();
	}
	
	public void closeDriver() {
		driver.close();
		
	}
}
