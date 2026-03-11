package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitlyWait {
public static void main(String[] args) {
	WebDriver d=new ChromeDriver();
	d.manage().window().maximize();
	d.get("https://demoapps.qspiders.com/ui?scenario=1"); 
	WebDriverWait wait=new WebDriverWait(d,Duration.ofSeconds(5));
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//section[text()='Dropdown']")));
	d.findElement(By.xpath("//section[text()='Dropdown']")).click();
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Single Select']")));
	d.findElement(By.xpath("//a[text()='Single Select']")).click();
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Country']//following-sibling::select")));
	WebElement country = d.findElement(By.xpath("//label[text()='Country']//following-sibling::select"));
	Select s=new Select(country);
	s.selectByIndex(7);
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='State']//following-sibling::select")));
	WebElement state = d.findElement(By.xpath("//label[text()='State']//following-sibling::select"));
	Select s1=new Select(state);
	s1.selectByIndex(17);
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='City']//following-sibling::select")));
	WebElement city=d.findElement(By.xpath("//label[text()='City']//following-sibling::select"));
	Select s2=new Select(city);
	s2.selectByIndex(2);
	
	d.quit();
}
}
