package popups.childwindowpopup;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleBrowser {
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
		for (String win : allwindows) {
			d.switchTo().window(win);
			System.out.println(win);
			Thread.sleep(3000);
			d.close();
		}
		
	}

}
