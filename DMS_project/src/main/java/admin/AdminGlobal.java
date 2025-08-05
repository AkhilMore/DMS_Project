package admin;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdminGlobal {
	
	String id ="EEF_Test_2";
	String pw ="Mobilise@EmployeFile123";
	
	WebDriver driver;
	
public void launch() {
	driver=new ChromeDriver();
	driver.manage().window().maximize();driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
	driver.get("https://access.uat.sodexonet.com/#/auth");
	
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[normalize-space()='Sodexo Global ID / Email Address / Mobile Phone']")));
element.click();
driver.findElement(By.xpath("//button[normalize-space()='Next']")).click();
	
	}	
public void id_pw() {
	driver.findElement(By.xpath("//input[@id='username']")).sendKeys(id);
	driver.findElement(By.xpath("//input[@id='password']")).sendKeys(pw);
	driver.findElement(By.xpath("//input[@id='kc-login']")).click();
	driver.findElement(By.xpath("//input[@id='mfaMethod_Email']")).click();
	driver.findElement(By.xpath("//button[@id='sendCodeBtn']")).click();
}
public void otp() {
	((JavascriptExecutor) driver).executeScript("window.open('https://yopmail.com/wm');");
	Set<String> handles = driver.getWindowHandles();
    for (String handle : handles) {
        driver.switchTo().window(handle);
        
        
    }
    
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    WebElement element = wait.until(ExpectedConditions.refreshed(
        ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='login']"))));
    element.sendKeys(id);
    driver.findElement(By.xpath("//i[@class='material-icons-outlined f36']")).click();
    }
	

public void Extract(){
	// Switch to iframe that contains the email content
    driver.switchTo().frame("ifinbox");
    driver.findElement(By.xpath("//div[@class='m']")).click(); // Click on first email

    // Switch to email body iframe
    driver.switchTo().defaultContent();
    driver.switchTo().frame("ifmail");

    // Extract text (example: OTP or specific line)
    WebElement message = driver.findElement(By.xpath("//div[@id='mail']//p")); // Change XPath based on your mail format
    String otp = message.getText();
    
    System.out.println("Extracted OTP/Text: " + otp);
}

	public static void main(String[] args) {
		AdminGlobal ab=new AdminGlobal();
		ab.launch();
		ab.id_pw();
		ab.otp();
		ab.Extract();

	}

}
