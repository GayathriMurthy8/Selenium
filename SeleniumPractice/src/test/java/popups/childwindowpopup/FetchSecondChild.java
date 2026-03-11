package popups.childwindowpopup;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchSecondChild {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		d.findElement(By.xpath("//section[text()='Popups']")).click();
		d.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		d.findElement(By.linkText("Multiple Windows")).click();
		d.findElement(By.xpath("//button[text()='Shop Now']")).click();
		Set<String> allwindows = d.getWindowHandles();
		Iterator<String> itr = allwindows.iterator();
		String pwin = itr.next();
		String cwin1=itr.next();
		String cwin2=itr.next();
		String cwin3=itr.next();
		d.switchTo().window(cwin2);
		String text = d.findElement(By.xpath("//h1[text()='Luxury Watch']")).getText();	
		System.out.println(text);
		d.findElement(By.xpath("//button[text()='Add to Cart']")).click();
		Thread.sleep(3000);
		d.close();
	}

}
