package pages;



import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

	public CartPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy (xpath = "//div[@class = 'shop-menu pull-right']//li[3]//a")
	private WebElement cartTab;
	
	@FindBy (xpath = "//table[@class = 'table table-condensed']//tbody//tr[1]//td[2]//a")
	private List<WebElement> addedItems;
	
	@FindBy (xpath = "//div[@class = 'container']//div[@class = 'col-sm-6']//a[text() = 'Proceed To Checkout']")
	private WebElement checkOutBtn;
	
	@FindBy (xpath = "//div[@class = 'container']//a[text() = 'Place Order']")
	private WebElement placeOrderBtn;
	
	ArrayList<String> cartItems = new ArrayList<String>();
	ArrayList<String> checkOutItems = new ArrayList<String>();
	
	public void getAddedItemsInCart() throws InterruptedException {
		
		cartTab.click();
		Thread.sleep(3000);
	//	scrollPageDown();
		
		for (int r=1; r<=2;r++) {
			WebElement cartItem = driver.findElement(By.xpath("//table[@class = 'table table-condensed']//tbody//tr["+r+"]//td[2]//a"));
			String cartItemName = cartItem.getText();
			System.out.println(cartItemName);
			cartItems.add(cartItemName);
		}
	//	scrollPageUp();
		
		clickUsingJavaScriptExecutor(checkOutBtn);	
	}
	
	public void verifyCheckOut() throws InterruptedException {
		
		moveToElement(placeOrderBtn);
		Thread.sleep(2000);
		
		for (int r=1; r<=2;r++) {
			WebElement checkoutItem = driver.findElement(By.xpath("//table[@class = 'table table-condensed']//tbody//tr["+r+"]//td[2]//a"));
			moveToElementJavaScriptExecutor(checkoutItem);
			String checkoutItemName = checkoutItem.getText();
			System.out.println(checkoutItemName);
			checkOutItems.add(checkoutItemName);
		}
	}
	
	
	public boolean validateAddedItemsAreCorrect() {
		Collections.sort(cartItems);
		Collections.sort(checkOutItems);
		
		boolean flag = false;
		
		if(cartItems.equals(checkOutItems)) {
			flag = true;
		}
		else {
			flag = false;
		}
		
		return flag;
	} 
	
	
	@FindBy (xpath = "//input[@name = 'name_on_card']")
	private WebElement nameOnCardField;
	
	@FindBy (xpath = "//input[@name = 'card_number']")
	private WebElement cardNumber;
	
	@FindBy (xpath = "//input[@name = 'cvc']")
	private WebElement cvc;
	
	@FindBy (xpath = "//input[@name = 'expiry_month']")
	private WebElement expiryMonth;
	
	@FindBy (xpath = "//input[@name = 'expiry_year']")
	private WebElement expiryYear;
	
	@FindBy (xpath = "//div[@class = 'row']//h2[@class = 'title text-center']/following :: p")
	private WebElement orderConfirmationMessage;
	
	@FindBy (xpath = "//div//button[@type = 'submit']")
	private WebElement payAndConfirmOrderbtn;
	
	public void placeOrder() {
		clickUsingJavaScriptExecutor(placeOrderBtn);
		
		nameOnCardField.sendKeys("TestUser");
		cardNumber.sendKeys("234232");
		cvc.sendKeys("212");
		expiryMonth.sendKeys("12");
		expiryYear.sendKeys("2029");
		
		clickUsingJavaScriptExecutor(payAndConfirmOrderbtn);
	}
	
	public String verifyOrderConfirmationMessage() {
		moveToElement(orderConfirmationMessage);
		waitTillVisibile(orderConfirmationMessage);
		return orderConfirmationMessage.getText();
	}
	
	
	

}
