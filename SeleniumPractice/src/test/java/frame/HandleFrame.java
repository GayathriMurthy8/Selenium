package frame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleFrame {
public static void main(String[] args) throws InterruptedException {
	WebDriver d=new ChromeDriver();
	d.manage().window().maximize();
	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	d.get("https://demoapps.qspiders.com/ui?scenario=1");
	d.findElement(By.xpath("//section[text()='Frames']")).click();
	d.findElement(By.xpath("//section[text()='iframes']")).click();
	Thread.sleep(3000);
	d.switchTo().frame(0);
	d.findElement(By.id("username")).sendKeys("Gayathri");
	d.switchTo().parentFrame();
	d.findElement(By.linkText("Nested iframe")).click();
	d.quit();
}
}
