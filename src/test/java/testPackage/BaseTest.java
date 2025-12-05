package testPackage;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import utils.ManageDriver;
import utils.readFromPropertyFile;

public class BaseTest {
	
	protected WebDriver driver;
	String urls = "https://automationexercise.com/";
	
	ManageDriver dr = new ManageDriver();
	readFromPropertyFile rfp = new readFromPropertyFile();
	
	@BeforeMethod
	@Parameters ({"url"})
	public void setUp(@Optional String url) throws IOException {
		driver = dr.getDriver("chrome");
		if(url != null) {
			driver.get(url);
		} else
			driver.get(urls);
		readFromPropertyFile.getFile("UserCredentials");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	@AfterTest
	public void tearDown() {
		dr.closeDriver();
	}

}
