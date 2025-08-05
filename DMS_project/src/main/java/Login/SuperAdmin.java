package Login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SuperAdmin {
WebDriver driver;
String uname ="superadmin",pw="Mobilise@accessapac";




public void login() {


driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://access.uat.sodexonet.com/#/auth?debugNew=true");
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
driver.findElement(By.xpath("//input[@formcontrolname=\"username\"]")).sendKeys(uname);
driver.findElement(By.xpath("//input[@id=\"fname\"]")).sendKeys(pw);
driver.findElement(By.tagName("body")).sendKeys(Keys.PAGE_DOWN);
driver.findElement(By.tagName("body")).sendKeys(Keys.PAGE_UP);
//WebElement element = driver.findElement(By.xpath("//button[@class=\"btn-dark-blue\"]"));
//element.click();


WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
WebElement bt = driver.findElement(By.xpath("//button[@class=\"btn-dark-blue\"]"));
bt.click();

}



	
	public static void main(String[] args) {

		SuperAdmin lg=new SuperAdmin();
		lg.login();
		

	}

}
