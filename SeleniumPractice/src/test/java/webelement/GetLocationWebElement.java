package webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetLocationWebElement {
	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		int x = d.findElement(By.name("q")).getLocation().getX();
		int y = d.findElement(By.name("q")).getLocation().getY();
		System.out.println("x-axis"+"="+x);
		System.out.println("y-axis"+"="+y);
		d.quit();
		
	}


}
