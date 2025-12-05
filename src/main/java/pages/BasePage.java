package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;


public class BasePage {

	protected WebDriver driver;
	protected Actions act;
	protected WebDriverWait wait;
	protected JavascriptExecutor js;

	public BasePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		this.act = new Actions(driver);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.js = (JavascriptExecutor)driver;
	}

	public void moveToElement(WebElement ele) {
		act.moveToElement(ele).build().perform();
	}

	public void mouseClick(WebElement ele) {
		act.click(ele).build().perform();
	}

	public void waitToClick(WebElement ele) {
		moveToElement(ele);
		wait.until(ExpectedConditions.elementToBeClickable(ele)).click();
	}

	public void waitTillVisibile(WebElement ele) {
		moveToElement(ele);
		wait.until(ExpectedConditions.visibilityOf(ele));
	}

	public void clickUsingJavaScriptExecutor(WebElement ele) {
		js.executeScript("arguments[0].scrollIntoView(true);", ele);
		js.executeScript("arguments[0].click();", ele);
	}

	public void moveToElementJavaScriptExecutor(WebElement ele) {
		js.executeScript("arguments[0].scrollIntoView(true);", ele);
	}

	public void scrollPageDown() {
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	}

	public void scrollPageUp() {
		js.executeScript("window.scrollBy(0,-300);");
	}

	public void safeClick(WebElement ele) {
		moveToElementJavaScriptExecutor(ele);
		waitToClick(ele);
	}

	public void clickScrollUpButtonJS() throws InterruptedException {
		Thread.sleep(1500);
		js.executeScript("document.getElementById('scrollUp').click();");
		Thread.sleep(1000);  
	}




}
