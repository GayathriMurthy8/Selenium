
package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByIndexing {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		driver.findElement(By.xpath("//input[@placeholder='Search for products, brands and more']")).sendKeys("tshirts");
		driver.findElement(By.xpath("//a[@class='desktop-submit']")).click();
		driver.findElement(By.xpath("//label[text()='HRX by Hrithik Roshan']")).click();
		Thread.sleep(3000);
	String text = driver.findElement(By.xpath("(//h3[text()='HRX by Hrithik Roshan'])[22]")).getText();
	Thread.sleep(3000);
	System.out.println(text);
	driver.quit();
	}

}
