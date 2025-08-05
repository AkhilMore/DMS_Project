package Login;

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

public class Login_Users {
WebDriver driver;
	
	
	public void EEF_Admin_BU() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://access.uat.sodexonet.com/#/auth?debugNew=true");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@id='gpid']")).sendKeys("EEF_Test_4");
		driver.findElement(By.xpath("//input[@id='fname']")).sendKeys("Mobilise@accessapac");
		//driver.findElement(By.xpath("//button[normalize-space()='login']")).click();
		driver.findElement(By.tagName("body")).sendKeys(Keys.PAGE_DOWN);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='login']")));
		element.click();
		
		
	}	

	
	public void HR_Manager_BU() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://access.uat.sodexonet.com/#/auth?debugNew=true");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@id='gpid']")).sendKeys("EEF_Test_9");
		driver.findElement(By.xpath("//input[@id='fname']")).sendKeys("Mobilise@accessapac");
		//driver.findElement(By.xpath("//button[normalize-space()='login']")).click();
		driver.findElement(By.tagName("body")).sendKeys(Keys.PAGE_DOWN);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='login']")));
		element.click();
		
		
	}	
	
	
	public void HR_Analytics_BU() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://access.uat.sodexonet.com/#/auth?debugNew=true");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@id='gpid']")).sendKeys("EEF_Test_14");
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
	
	
	public static void main(String[] args) {
	
		Login_Users lg=new Login_Users();
		lg.EEF_Admin_BU();
		lg.EEF();
		//lg.HR_Manager_BU();
		//lg.EEF();
		//lg.HR_Analytics_BU();
		//lg.EEF();
	}

}
