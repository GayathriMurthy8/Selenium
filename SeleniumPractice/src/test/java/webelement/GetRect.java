package webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetRect {
	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.flipkart.com/");
		int height = d.findElement(By.name("q")).getRect().getHeight();
		int width = d.findElement(By.name("q")).getRect().getWidth();
		int x = d.findElement(By.name("q")).getRect().getX();
		int y = d.findElement(By.name("q")).getRect().getY();
		System.out.println("Height"+"="+height);
		System.out.println("Width"+"="+width);
		System.out.println("x-axis"+"="+x);
		System.out.println("y-axis"+"="+y);
		d.quit();
		
	}

}
