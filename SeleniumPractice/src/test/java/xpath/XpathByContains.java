package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByContains {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		d.findElement(By.name("q")).sendKeys("samsung 32 inch tv");
		d.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		String text = d.findElement(By.xpath("//div[contains(text(),'Samsung 80 cm (32 Inch) HD Ready LED Smart Tizen TV ')]")).getText();
		System.out.println(text);
		d.quit();
		

}
}