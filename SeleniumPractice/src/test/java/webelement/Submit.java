package webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Submit {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		d.findElement(By.xpath("//section[text()='Button']")).click();
		Thread.sleep(3000);
		d.findElement(By.xpath("//a[text()='Submit Click']")).click();
		Thread.sleep(3000);
		d.findElement(By.id("sat_a")).click();
		Thread.sleep(3000);
		d.findElement(By.id("sat_a")).submit();
		d.quit();
	
	}

}
