package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ImplicitWait {
	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1"); 
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.findElement(By.xpath("//section[text()='Dropdown']")).click();
		
		d.findElement(By.xpath("//a[text()='Single Select']")).click();
		
		WebElement country = d.findElement(By.xpath("//label[text()='Country']//following-sibling::select"));
		Select s=new Select(country);
		s.selectByIndex(7);
		
		WebElement state = d.findElement(By.xpath("//label[text()='State']//following-sibling::select"));
		Select s1=new Select(state);
		s1.selectByIndex(17);
		
		WebElement city=d.findElement(By.xpath("//label[text()='City']//following-sibling::select"));
		Select s2=new Select(city);
		s2.selectByIndex(2);
		
		d.quit();
	}

}
