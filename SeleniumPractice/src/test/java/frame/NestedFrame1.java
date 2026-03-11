package frame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFrame1 {
	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		d.findElement(By.xpath("//section[text()='Frames']")).click();
		d.findElement(By.xpath("//section[text()='iframes']")).click();
		d.findElement(By.linkText("Nested iframe")).click();
		d.switchTo().frame(0);
		String email = d.findElement(By.xpath("//p[text()='Admin@gmail.com']")).getText();
		d.switchTo().frame(0);
		d.findElement(By.id("email")).sendKeys(email);
		d.switchTo().parentFrame();
	}

}
