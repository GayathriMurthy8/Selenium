package dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultipleDropDown {
public static void main(String[] args) throws InterruptedException {
	
	WebDriver d=new ChromeDriver();
	d.manage().window().maximize();
	d.get("https://demoapps.qspiders.com/ui?scenario=1"); 
	Thread.sleep(5000);
	d.findElement(By.xpath("//section[text()='Dropdown']")).click();
	Thread.sleep(4000);
	d.findElement(By.xpath("//a[text()='Multi Select']")).click();
	Thread.sleep(4000);
	WebElement address = d.findElement(By.id("select-multiple-native"));
	Select s= new Select(address);
	s.selectByIndex(15);
	s.selectByValue("White Gold Plated Princess");
	s.selectByVisibleText("Solid Gold Petite Mi...");
	s.selectByContainsVisibleText("John ");
	Thread.sleep(4000);
//	s.deselectByIndex(15); 
//	s.deselectByVisibleText("Solid Gold Petite Mi...");
//	s.deselectAll();
	String option = s.getFirstSelectedOption().getText();
	System.out.println(option);
	Thread.sleep(4000);
//	d.findElement(By.xpath("//button[text()='Add']")).click();
//	Thread.sleep(4000);
	d.quit();
	
	
	
}
}
