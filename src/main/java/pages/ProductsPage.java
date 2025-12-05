package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductsPage extends BasePage {
	
	public ProductsPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy (xpath = "//div[@class = 'shop-menu pull-right']//li[2]//a")
	private WebElement productButton;
	
	@FindBy (xpath = "//input[@type = 'text']")
	private WebElement SearchBox;
	
	@FindBy (xpath = "//button[@id = 'submit_search']")
	private WebElement SearchButton;
	
	@FindBy (xpath = "//div[@class = 'features_items']//div[@class = 'product-image-wrapper']")
	private List<WebElement> productsList;
	
	@FindBy(xpath = "//div[@class = 'product-image-wrapper']//a[contains(@class,'add-to-cart')]")
	private List<WebElement> addToCart;
	
	@FindBy(xpath = "//button[text() = 'Continue Shopping']")
	private WebElement continueShoppingButton;
	
	@FindBy (xpath = "//div[@class = 'shop-menu pull-right']//li[2]//a")
	private WebElement cartButton;
	
	public void addSelectedProductsToCart(String ProductName, int numberofProducts) throws InterruptedException {
		SearchBox.sendKeys(ProductName);
		clickUsingJavaScriptExecutor(SearchButton);

		for (int i=1; i<=numberofProducts;i++) {
			
			WebElement product = driver.findElement(By.xpath("(//div[@class = 'features_items']//div[@class = 'product-image-wrapper'])["+i+"]"));
			moveToElement(product);
			Thread.sleep(2000);
			WebElement addToCart = driver.findElement(By.xpath("(//div[@class = 'product-image-wrapper']//a[contains(@class,'add-to-cart')])["+i+"]"));
			clickUsingJavaScriptExecutor(addToCart);
			continueShoppingButton.click();
		}
		
		cartButton.click();
	}
	
	@FindBy(xpath = "//div[@class = 'container']//h2[text() = 'All Products']")
	private WebElement AllProductsMessage;
	
	public boolean verifyAllProductsPage() {
		productButton.click();
		String actualText = AllProductsMessage.getText();
		String expectedText = "All Products";
		boolean text = actualText.equalsIgnoreCase(expectedText);
		return text;	
	}
	
	@FindBy (xpath = "//div[@class = 'choose']//li[1]//a")
	private WebElement viewProductBtn;
	
	@FindBy (xpath = "//input[@type = 'text']")
	private WebElement nameField;
	
	@FindBy (xpath = "//input[@type = 'email']")
	private WebElement emailField;
	
	@FindBy (xpath = "//input[@type = 'email']/following :: textarea")
	private WebElement textArea;
	
	@FindBy (xpath = "//button[@type = 'submit']")
	private WebElement submitBtn;
	
	public void writeReview() {
		clickUsingJavaScriptExecutor(viewProductBtn);
		moveToElementJavaScriptExecutor(nameField);
		nameField.sendKeys("TestUser");
		emailField.sendKeys("abc@gmail.com");
		textArea.sendKeys("Good Product");
		
		submitBtn.click();
	}
	
	@FindBy (xpath = "//div[@id = 'review-section']//span")
	private WebElement reviewSuccessMessage;
	
	public boolean validateReview() {
		boolean displayed = reviewSuccessMessage.isDisplayed();
		return displayed;
	}
	
	@FindBy(xpath = "//div[@class = 'container']//h2[text() = 'Brands']")
	private WebElement Brands;
	
	public boolean verifyBrandsareVisible() {	
		productButton.click();
		boolean displayed = Brands.isDisplayed();
		return displayed;	
	}
	
	@FindBy (xpath = "//div[@class = 'brands-name']//li//a[text() = 'Polo']")
	private WebElement PoloBrand;
	
	@FindBy (xpath = "//div[@class = 'container']//h2[text() = 'Brand - Polo Products']")
	private WebElement PoloBrandProducts;
	
	public boolean selectABrandAndVerify() {
		waitToClick(PoloBrand);
		moveToElement(PoloBrandProducts);
		String text = PoloBrandProducts.getText().toLowerCase();
		boolean contains = text.contains("polo");
		return contains;
	}
	
	@FindBy (xpath = "//div[@class = 'brands-name']//li//a[text() = 'Madame']")
	private WebElement MadameBrand;
	
	@FindBy (xpath = "//div[@class = 'container']//h2[text() = 'Brand - Madame Products']")
	private WebElement MadameBrandProducts;
	
	public boolean selectAlternateBrandAndVerify() {
		waitToClick(MadameBrand);
		moveToElement(MadameBrandProducts);
		String text = MadameBrandProducts.getText().toLowerCase();
		boolean contains = text.contains("madame");
		return contains;
	}
	

}
