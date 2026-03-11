package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByTextHpLaptops {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		d.findElement(By.name("q")).sendKeys("hp laptops");
		d.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		String text = d.findElement(By.xpath("//div[text()='HP 15 Intel Core i5 13th Gen 1334U - (16 GB/512 GB SSD/Windows 11 Home) 15-fd0576TU / 15-fd0467TU Thin...']")).getText();
		System.out.println(text);
		d.quit();
		
	}

}
