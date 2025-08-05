package Login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class log {
WebDriver driver;

public void launch() {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	driver.get("https://access.uat.sodexonet.com/#/auth?debugNew=true");
	driver.findElement(By.tagName("body")).sendKeys(Keys.PAGE_DOWN);
	driver.findElement(By.tagName("body")).sendKeys(Keys.PAGE_DOWN);
	driver.findElement(By.xpath("//input[@formcontrolname=\"username\"]")).sendKeys("superadmin");
	driver.findElement(By.xpath("//input[@id=\"fname\"]")).sendKeys("Mobilise@accessapac");
	
}



	public static void main(String[] args) {
		
		log lg=new log();
		lg.launch();
	

	}

}
