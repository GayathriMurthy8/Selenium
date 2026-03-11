package popups.childwindowpopup;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewTab {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		d.findElement(By.xpath("//section[text()='Popups']")).click();
		d.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		d.findElement(By.linkText("New Tab")).click();
		Thread.sleep(3000);
		d.findElement(By.xpath("//h2[text()='Watches']/following-sibling::button")).click();
		Set<String> allwinid = d.getWindowHandles();
		Iterator<String> itr = allwinid.iterator();
		String ptab = itr.next();
		String ctab = itr.next();
		d.switchTo().window(ctab);
		String text = d.findElement(By.xpath("//h1[text()='Luxury Watch']")).getText();
		System.out.println(text);
		Thread.sleep(3000);
		d.close();
		
		
	}

}
