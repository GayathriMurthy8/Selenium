package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginToInstagram {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys("_gayathri.murthy_");
		driver.findElement(By.id("pass")).sendKeys("Gayathri$2003$");
		driver.findElement(By.name("login")).click();	
		Thread.sleep(5000);
		driver.quit();
		
	}
}
