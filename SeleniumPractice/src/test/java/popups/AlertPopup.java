package popups;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPopup {
	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.findElement(By.xpath("//section[text()='Popups']")).click();
		d.findElement(By.xpath("//section[text()='Javascript']")).click();
		d.findElement(By.xpath("//td[text()='Levis Shirt']/preceding-sibling::td/child::input")).click();
		d.findElement(By.id("deleteButton")).click();
		Alert a = d.switchTo().alert();
		a.accept();
		d.quit();
	}

}
