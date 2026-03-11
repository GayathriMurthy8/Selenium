package frame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFrame {
public static void main(String[] args) throws InterruptedException {
	WebDriver d=new ChromeDriver();
	d.manage().window().maximize();
	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	d.get("https://demoapps.qspiders.com/ui?scenario=1");
	d.findElement(By.xpath("//section[text()='Frames']")).click();
	d.findElement(By.xpath("//section[text()='iframes']")).click();
	d.findElement(By.linkText("Nested iframe")).click();
	Thread.sleep(3000);
	d.switchTo().frame(0);
	Thread.sleep(3000);
	d.switchTo().frame(0);
	d.findElement(By.id("email")).sendKeys("gayathri@123");
	d.quit();
}
}
