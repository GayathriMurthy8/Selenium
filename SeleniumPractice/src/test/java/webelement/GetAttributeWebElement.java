package webelement;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttributeWebElement {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		Thread.sleep(3000);
		String text = d.findElement(By.xpath("//span[text()='Explore the things ']")).getAttribute("style");
		System.out.println(text);
		d.quit();
		
	}

}
