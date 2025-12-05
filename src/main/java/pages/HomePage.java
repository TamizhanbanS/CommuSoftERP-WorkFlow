package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//div[@class = 'shop-menu pull-right']//li[1]")
	private WebElement homeButton;
	
	@FindBy (xpath = "//div[@class = 'shop-menu pull-right']//li[2]//a")
	private WebElement productButton;

	public boolean VerifyHomePage() {
		return homeButton.isDisplayed();
	}
	
	public void clickProductsTab() {
		productButton.click();
	}
	
	public boolean verifyProductsPage() {
		boolean flag = false;
		String currentUrl = driver.getCurrentUrl();
		if(currentUrl.contains("products")) {
			flag = true;
		}
		return flag;	
	}
	
	@FindBy (xpath = "//div[@class = 'container']//div[@class = 'single-widget']//h2")
	private WebElement subscriptionText;
	
	public boolean verifySubscriptionText() {
		
		scrollPageDown();
		moveToElement(subscriptionText);
		String recText = subscriptionText.getText().toLowerCase();
		boolean contains = recText.contains("subscription");
		return contains;
	}
	
	@FindBy (xpath = "//div[@class = 'footer-bottom']/following :: a[@id = 'scrollUp']//i")
	private WebElement scrollUpButton;
	
	@FindBy (xpath = "//div[contains(@class,'item')]//h2[contains(text(), 'Full-Fledged')]")
	private WebElement homePageTextMessage;
	
	public void clickScrollUpBtn() throws InterruptedException {
		scrollPageDown();
		clickScrollUpButtonJS();
	}
	
	public boolean verifyHomePageWelcomeText() throws InterruptedException {
		waitTillVisibile(homePageTextMessage);
		moveToElement(homePageTextMessage);
		boolean displayed = homePageTextMessage.isDisplayed();
		return displayed;
		
	}

}
