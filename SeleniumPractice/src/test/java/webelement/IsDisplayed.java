package webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayed {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		boolean output = d.findElement(By.xpath("//span[text()='Login']")).isDisplayed();
		System.out.println(output);
		d.quit();
		
		
	}

}
