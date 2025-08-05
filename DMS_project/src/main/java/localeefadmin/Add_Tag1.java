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
import org.openqa.selenium.support.ui.WebDriverWait;

public class Add_Tag1 {
	WebDriver driver;
	String Tag_name="PassportT1";
	
public void launch () {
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
	
public void addtg() {
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    WebElement adtg = wait.until(ExpectedConditions.refreshed(
        ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='card-body py-2']//a[@class='nav-link ng-star-inserted'][normalize-space()='Tags']"))));
    adtg.click();
    
    driver.findElement(By.xpath("//button[normalize-space()='Add Tags']")).click();
driver.findElement(By.xpath("//input[@placeholder='Type Here...']")).sendKeys(Tag_name);

JavascriptExecutor js = (JavascriptExecutor) driver;
js.executeScript("window.scrollTo(0, document.body.scrollHeight)");

driver.findElement(By.xpath("//div[5]//div[1]//div[1]//div[3]//input[1]")).click();

}

public void sv () {
	driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
	
}

public void searchTag() {
	driver.findElement(By.xpath("//input[@id='search']")).sendKeys(Tag_name);
	driver.findElement(By.xpath("//img[@alt='Search Employee']")).click();


}

	

	public static void main(String[] args) throws InterruptedException {
		Add_Tag1 ad=new Add_Tag1();
		ad.launch();
		ad.EEF();
		ad.addtg();
		Thread.sleep(5000);
		ad.sv();
		Thread.sleep(9000);
		ad.searchTag();
	}

}
