package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IdLocator {
public static void main(String[] args) throws InterruptedException {
	
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("file:///C:/Users/Admin/OneDrive/Desktop/weblimk.html");
	WebElement address = driver.findElement(By.id("fb"));
	Thread.sleep(3000);
	address.click();
	Thread.sleep(5000);
	driver.quit();
}
}
