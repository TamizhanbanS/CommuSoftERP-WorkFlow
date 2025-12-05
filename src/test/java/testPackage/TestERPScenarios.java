package testPackage;


import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductsPage;
import pages.TestCasesPage;
import utils.readFromPropertyFile;

public class TestERPScenarios extends BaseTest {
	
	SoftAssert soft = new SoftAssert();
	
	@Test (priority = 0)
	public void testingProductOrdered() throws InterruptedException {
		
		LoginPage lp = new LoginPage(driver);
		
		lp.LoginApplication(readFromPropertyFile.getValueofKey("UserName"), readFromPropertyFile.getValueofKey("Password"));
		
		HomePage hp = new HomePage(driver);
		boolean verifyHomePage = hp.VerifyHomePage();
		soft.assertTrue(verifyHomePage, "Navigated to HomePage Successfully");
		hp.clickProductsTab();
		boolean verifyProductPage = hp.verifyProductsPage();
		soft.assertTrue(verifyProductPage, "Navigated to Product Page Successfully");
		
		ProductsPage pp = new ProductsPage(driver);
		pp.addSelectedProductsToCart("Sleeveless", 3); 
		
		CartPage cp = new CartPage(driver);
		cp.getAddedItemsInCart();
		cp.verifyCheckOut();
		boolean checkcartItems = cp.validateAddedItemsAreCorrect();
		soft.assertTrue(checkcartItems, "The added cart Item Matches");
		cp.placeOrder();
		String actualMessage = cp.verifyOrderConfirmationMessage();
		System.out.println(actualMessage);
		String expectedMessage = "Congratulations! Your order has been confirmed!";
		Assert.assertTrue(actualMessage.equalsIgnoreCase(expectedMessage), "Order not placed correctly");
		
		soft.assertAll();
	}
	
	@Test (priority = 1)
	public void testingAddReviewOnProduct() {
		ProductsPage pp = new ProductsPage(driver);
		boolean verifyAllProducts = pp.verifyAllProductsPage();
		soft.assertTrue(verifyAllProducts, "Navigated to All Products page successfully");
		
		pp.writeReview();
		boolean successMessage = pp.validateReview();
		soft.assertTrue(successMessage,"Review submitted successfully");
		
		soft.assertAll();
	}
	
	@Test (priority = 2)
	public void testingViewAndCartBrandProducts() {
		ProductsPage pp = new ProductsPage(driver);
		boolean verifyBrand = pp.verifyBrandsareVisible();
		soft.assertTrue(verifyBrand, "Brands Are visible in the Products Page");
		
		boolean PoloBrandVerify = pp.selectABrandAndVerify();	
		soft.assertTrue(PoloBrandVerify, "The Selected Brand is getting displayed as expected");
		
		boolean MadameBrandVerify = pp.selectAlternateBrandAndVerify();	
		soft.assertTrue(MadameBrandVerify, "An Alternate Brand is getting selected and displayed in Product Page as expected");
		
		soft.assertAll();
	}
	
	@Test (priority = 3)
	public void testingScrollUpAndScrollDownFunctionality() throws InterruptedException {
		HomePage hp = new HomePage(driver);
		boolean verifyHomePage = hp.VerifyHomePage();
		soft.assertTrue(verifyHomePage, "Navigated to HomePage Successfully");
		
		boolean verifySubscription = hp.verifySubscriptionText();
		soft.assertTrue(verifySubscription, "Subscription Message is Visible");
		hp.clickScrollUpBtn();
		boolean verifyHomePageText = hp.verifyHomePageWelcomeText();
		soft.assertTrue(verifyHomePageText, "Home Page is text is visible as expected");
		
		soft.assertAll();
	}
	
	@Test (priority = 4)
	public void writeTestCases() throws IOException {
		TestCasesPage tp = new TestCasesPage(driver);
		tp.writeTestCasesInFile();
	}
	
	
	
	

}
