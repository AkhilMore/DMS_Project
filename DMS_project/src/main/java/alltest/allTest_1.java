package alltest;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class allTest_1 {
	
	WebDriver driver;
	
	public void launch() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://access.uat.sodexonet.com/#/auth?debugNew=true");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@id='gpid']")).sendKeys("EEF_Test_6");
		driver.findElement(By.xpath("//input[@id='fname']")).sendKeys("Mobilise@accessapac");
		//driver.findElement(By.xpath("//button[normalize-space()='login']")).click();
		driver.findElement(By.tagName("body")).sendKeys(Keys.PAGE_DOWN);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='login']")));
		element.click();
		
		
	}

	public void EEF() {
		((JavascriptExecutor) driver).executeScript("window.open('https://access.uat.sodexonet.com/#/dms/doc-master');");
		Set<String> handles = driver.getWindowHandles();
	    for (String handle : handles) {
	        driver.switchTo().window(handle);
	    }
	        
	        }
	
	public void Add_DocType()  {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    WebElement docTypesection = wait.until(ExpectedConditions.refreshed(
	        ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='card-body py-2']//a[@class='nav-link ng-star-inserted'][normalize-space()='Document Types']"))));
	    docTypesection.click();
	}
	
public void doc_type_mapping() {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	WebElement docmap= wait.until(ExpectedConditions.refreshed(
ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='tab-sections']"))));
	docmap.click();
	
	
	driver.findElement(By.xpath("//button[normalize-space()='Add Document Type Mapping']")).click();
driver.findElement(By.xpath("//span[@class='select2-selection__rendered ng-star-inserted']")).click();
driver.findElement(By.xpath("//li[@id='select2-8-option-0']")).click();


//driver.findElement(By.xpath("//span[@class='select2-selection__placeholder ng-star-inserted']")).click();
//driver.findElement(By.xpath("//div[contains(text(),'BRAZIL00 BRAZIL Business Support')]")).click();



}

public void te() {
	
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	WebElement docmap= wait.until(ExpectedConditions.refreshed(
ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='tab-sections']"))));
	docmap.click();
	
	
	driver.findElement(By.xpath("//button[normalize-space()='Add Document Type Mapping']")).click();
	
	//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    // Select "Business Unit" from Scope dropdown
    WebElement scopeDropdown = wait.until(ExpectedConditions.elementToBeClickable(
        By.xpath("//label[text()='Select Scope']/following-sibling::select")));
    new Select(scopeDropdown).selectByVisibleText("Business Unit");

    // Select Scope:Business Unit value
    WebElement scopeBUInput = wait.until(ExpectedConditions.elementToBeClickable(
        By.xpath("//label[contains(text(),'Scope:Business Unit')]/following-sibling::div//input")));
    scopeBUInput.click();
    scopeBUInput.sendKeys("BRAZIL04 BRAZIL Education");

    // Select from dropdown (if list appears)
    WebElement buOption = wait.until(ExpectedConditions.elementToBeClickable(
        By.xpath("//div[contains(text(),'BRAZIL04 BRAZIL Education')]")));
    buOption.click();

    // Select Document Type List
    WebElement docTypeDropdown = wait.until(ExpectedConditions.elementToBeClickable(
        By.xpath("//label[text()='Select Document Type List']/following-sibling::select")));
    new Select(docTypeDropdown).selectByIndex(1); // or use .selectByVisibleText("...")

    // Enter Retention Period
    WebElement retentionInput = driver.findElement(
        By.xpath("//input[@placeholder='Enter Retention Period']"));
    retentionInput.sendKeys("5");  // Example: 5 years

    // Click Save
    WebElement saveBtn = driver.findElement(By.xpath("//button[normalize-space()='Save']"));
    saveBtn.click();

    System.out.println("Document Type Mapping Done");
	
}

	

	public static void main(String[] args) throws InterruptedException {
		allTest_1 at=new allTest_1();
		at.launch();
		at.EEF();
		at.Add_DocType();
		Thread.sleep(5000);
		//at.doc_type_mapping();
		at.te();

	}

}
