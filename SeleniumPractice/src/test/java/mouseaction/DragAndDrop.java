package mouseaction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
public static void main(String[] args) throws InterruptedException {
	WebDriver d=new ChromeDriver();
	d.manage().window().maximize();
	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	d.get("https://demoapps.qspiders.com/ui?scenario=1");
	d.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
	d.findElement(By.xpath("//section[text()='Drag & Drop']")).click();
	d.findElement(By.linkText("Drag Position")).click();
	WebElement sources = d.findElement(By.xpath("//div[text()='Mobile Charger']"));
	WebElement destiny = d.findElement(By.xpath("//div[text()='Mobile Accessories']"));
	Actions a=new Actions(d);
	a.dragAndDrop(sources, destiny).perform();
	Thread.sleep(3000);
	WebElement sources1=d.findElement(By.xpath("//div[text()='Laptop Charger']"));
	WebElement destiny1 = d.findElement(By.xpath("//div[text()='Laptop Accessories']"));
	Actions a1=new Actions(d);
	a1.dragAndDrop(sources1, destiny1).perform();
	Thread.sleep(3000);
	WebElement sources3 = d.findElement(By.xpath("//div[text()='Mobile Cover']"));
	WebElement destiny3 = d.findElement(By.xpath("//div[text()='Mobile Accessories']"));
	Actions a3=new Actions(d);
	a3.dragAndDrop(sources3, destiny3).perform();
	Thread.sleep(3000);
	WebElement sources4 = d.findElement(By.xpath("//div[text()='Laptop Cover']"));
	WebElement destiny4 = d.findElement(By.xpath("//div[text()='Laptop Accessories']"));
	Actions a4=new Actions(d);
	a4.dragAndDrop(sources4 ,destiny4).perform();
	Thread.sleep(3000);
	d.quit();
}
}
