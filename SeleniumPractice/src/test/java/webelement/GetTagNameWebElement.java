package webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTagNameWebElement {
public static void main(String[] args) {
	WebDriver d=new ChromeDriver();
	d.manage().window().maximize();
	d.get("https://www.flipkart.com/");
	String tag = d.findElement(By.name("q")).getTagName();
	System.out.println(tag);
	d.quit();
}
}
