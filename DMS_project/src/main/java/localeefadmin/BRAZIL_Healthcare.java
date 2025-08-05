package localeefadmin;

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

public class BRAZIL_Healthcare {
	
	WebDriver driver;
	String d_code="BR_health";
	int Priority=3;
	String AutoDetect="New_add";
	
	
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

	//driver.findElement(By.xpath("//div[@class='card-body py-2']//a[@class='nav-link ng-star-inserted'][normalize-space()='Document Types']")).click();
	driver.findElement(By.xpath("//button[normalize-space()='Add Document Types']")).click();
	driver.findElement(By.xpath("//input[@placeholder='Enter Document Type Code']")).sendKeys(d_code);
	WebElement is_date =driver.findElement(By.xpath("//select[@formcontrolname='is_date_applicable']"));
Select select=new Select(is_date);
select.selectByValue("0");


WebElement is_Archiv =driver.findElement(By.xpath("//select[@formcontrolname='is_archive_allow']"));
Select ar=new Select(is_Archiv);
ar.selectByValue("0");

WebElement is_delet =driver.findElement(By.xpath("//select[@formcontrolname='is_delete_allow']"));
Select dl=new Select(is_delet);
dl.selectByValue("1");

WebElement is_export =driver.findElement(By.xpath("//select[@formcontrolname='is_export']"));
Select exp=new Select(is_export);
exp.selectByValue("0");


WebElement is_print =driver.findElement(By.xpath("//select[@formcontrolname='is_print']"));
Select prnt=new Select(is_print);
prnt.selectByValue("0");


WebElement is_Mandt =driver.findElement(By.xpath("//select[@formcontrolname='is_mandatory']"));
Select mand=new Select(is_Mandt);
mand.selectByValue("0");

driver.findElement(By.xpath("//input[@placeholder='Enter priority']")).sendKeys("3");

WebElement is_lig =driver.findElement(By.xpath("//select[@formcontrolname='is_legal']"));
Select leg=new Select(is_lig);
leg.selectByValue("0");
driver.findElement(By.xpath("//input[@placeholder='Type Here...']")).sendKeys("TestDocument");


JavascriptExecutor js = (JavascriptExecutor) driver;
js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

driver.findElement(By.xpath("//div[5]//div[1]//div[1]//div[3]//input[1]")).click();





}

public void save() {
	driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
}

public void DocMapping() {
	
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	WebElement docmap= wait.until(ExpectedConditions.refreshed(
ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='tab-sections']"))));
	docmap.click();
	
	
	driver.findElement(By.xpath("//button[normalize-space()='Add Document Type Mapping']")).click();
driver.findElement(By.xpath("//span[@class='select2-selection__rendered ng-star-inserted']")).click();
driver.findElement(By.xpath("//li[@id='select2-8-option-0']")).click();


driver.findElement(By.xpath("//span[@class='select2-selection__placeholder ng-star-inserted']")).click();
//driver.findElement(By.xpath("//input[@id='select2-9-search-field']")).sendKeys("TestDocument");	





}


	public static void main(String[] args) throws InterruptedException  {
		
		BRAZIL_Healthcare bh=new BRAZIL_Healthcare();
		bh.launch();
		bh.EEF();
		
		bh.Add_DocType();
		Thread.sleep(9000);
		bh.save();
		Thread.sleep(9000);
		bh.DocMapping();
	}

}
