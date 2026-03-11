package mouseaction;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {
public static void main(String[] args) throws AWTException, InterruptedException {
	WebDriver d=new ChromeDriver();
	d.manage().window().maximize();
	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	d.get("https://www.facebook.com/");
	WebElement address = d.findElement(By.linkText("Forgotten password?"));
	Actions a=new Actions(d);
	a.contextClick(address).perform();
	Robot r =new Robot();
	r.keyPress(KeyEvent.VK_T);
	Thread.sleep(3000);
	d.quit();
	
	
}
}
