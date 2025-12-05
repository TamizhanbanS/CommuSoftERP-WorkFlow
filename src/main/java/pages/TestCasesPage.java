package pages;

import java.io.IOException;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.WriteFile;


public class TestCasesPage extends BasePage {

	public TestCasesPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//div[@class = 'shop-menu pull-right']//li[6]")
	private WebElement testCasesTab;
	
	@FindBy(xpath = "//div[@class = 'panel-heading']//a/u")
	private List<WebElement> testCaseHeader;
	
	@FindBy (xpath = "//div[@id = 'collapse1']//ul//li")
	private List<WebElement> testCaseSteps;
	
	WriteFile fwc = new WriteFile();
	
	
	public void writeTestCasesInFile() throws IOException {
		
		fwc.enterFileName("TestCases");
		
		testCasesTab.click();
		int numberOftestCases = testCaseHeader.size();
		System.out.println(numberOftestCases);
		
		for (int i=1; i<=numberOftestCases;i++) {
			WebElement testCaseHeaderElement = driver.findElement(By.xpath("(//div[@class = 'panel-heading']//a/u)["+i+"]"));
			String testCaseHeader = testCaseHeaderElement.getText();
			fwc.writeContent(testCaseHeader + "\n");
			
			System.out.println(testCaseHeader);
			
			clickUsingJavaScriptExecutor(testCaseHeaderElement);
			
			List<WebElement> totalTestCases = driver.findElements(By.xpath("//div[@id = 'collapse"+i+"']//ul//li"));
			int totalTestCasesCount = totalTestCases.size();
			
			for (int j = 1; j<=totalTestCasesCount; j++) {
				WebElement testStepsElement = driver.findElement(By.xpath("(//div[@id = 'collapse"+i+"']//ul//li)["+j+"]"));
				String testStep = testStepsElement.getText();
				System.out.println(testStep);
				fwc.writeContent(testStep + "\n");
			}
			
			fwc.writeContent("\n");
		}
		
		fwc.closeFile();
	}
	
	

}
