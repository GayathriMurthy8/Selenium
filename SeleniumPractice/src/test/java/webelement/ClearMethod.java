package webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClearMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		d.findElement(By.name("email")).sendKeys("abc@gmail.com");
		Thread.sleep(3000);
		d.findElement(By.name("email")).clear();
		Thread.sleep(3000);
		d.quit();
		
	}

}
