package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAttribute {
	public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.youtube.com/");
	driver.findElement(By.xpath("//input[@class='ytSearchboxComponentInput yt-searchbox-input title']")).sendKeys("tom and jerry");
	Thread.sleep(3000);
	driver.findElement(By.xpath("//button[@class='ytSearchboxComponentSearchButton']")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//a[@title='Tom & Jerry | Tom & Jerry in Full Screen | Classic Cartoon Compilation | WB Kids']")).click();
//	Thread.sleep(3000);
//	driver.findElement(By.xpath("//span[@class='ytp-skip-ad-button__icon']")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//button[@class='ytp-fullscreen-button ytp-button']")).click();
	Thread.sleep(8000);
	driver.quit();
	}

}  
