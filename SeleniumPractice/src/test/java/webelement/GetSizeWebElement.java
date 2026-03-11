package webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSizeWebElement {
	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		int height = d.findElement(By.name("q")).getSize().getHeight();
		int width = d.findElement(By.name("q")).getSize().getWidth();
		System.out.println("Height"+"="+height);
		System.out.println("Width"+"="+width);
		d.quit();
		
	}

}
