package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//div[@class = 'shop-menu pull-right']//li[4]//a")
	private WebElement LoginTab;
	
	@FindBy (xpath = "//input[@type = 'email']")
	private WebElement emailField;
	
	@FindBy (xpath = "//input[@type = 'password']")
	private WebElement passWordField;
	
	@FindBy (xpath = "//button[@type = 'submit']")
	private WebElement loginBtn;
	
	public void LoginApplication(String UserName, String PassWord) {
		LoginTab.click();
		emailField.sendKeys(UserName);
		passWordField.sendKeys(PassWord);
		moveToElement(loginBtn);
		clickUsingJavaScriptExecutor(loginBtn);
	}

}
