package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByContainExpAmazon {
	public static void main(String[] args) {
		 WebDriver d=new ChromeDriver();
		 d.manage().window().maximize();
		 d.get("https://www.amazon.com/");
		 d.findElement(By.id("twotabsearchtextbox")).sendKeys("redmi note 10");
		 d.findElement(By.xpath("//input[@type='submit']")).click();
		String text = d.findElement(By.xpath("//span[contains(text(),'Redmi Note 14 4G LTE (for Tmobile Mint Tello Global) (256GB + 8GB) 6.67\" 120Hz 108MP AI Camera G')]")).getText();
		System.out.println(text);
		d.quit();
	}

}
