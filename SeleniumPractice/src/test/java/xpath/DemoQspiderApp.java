package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoQspiderApp {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demoapps.qspiders.com/");
	Thread.sleep(3000);
	driver.findElement(By.xpath("(//main[@data-aos='zoom-in'])[2]")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//section[text()='Web Table']")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//a[text()='Dynamic Web Table']")).click();
	Thread.sleep(3000);
	String name = driver.findElement(By.xpath("//th[text()='Apple iPhone']")).getText();
	String price = driver.findElement(By.xpath("//th[text()='Apple iPhone']/../td[4]")).getText();
	System.out.println(name+"----->"+price);
	Thread.sleep(3000);
	driver.quit();
}
}
