package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByIndependent {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.amazon.in/");
		Thread.sleep(3000);
		d.navigate().refresh();
		d.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("fastrack watches for women");
		d.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		String price = d.findElement(By.xpath("//span[contains(text(),'Fastrack Vyb Runway Quartz Analog Mint ')]/../../../../../div[2]/div[3]/div/div/a/span/span[2]")).getText();
		System.out.println(price);
		Thread.sleep(3000);
		d.quit();
	}

}
