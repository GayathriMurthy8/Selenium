package mouseaction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollToParticularElement {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.manage().window().maximize();
		d.get("https://www.bbc.com/news");
		int y = d.findElement(By.xpath("//h2[text()='Sport']")).getLocation().getY();
		JavascriptExecutor j=(JavascriptExecutor)d;
		j.executeScript("window.scrollBy(0,"+y+")");
		Thread.sleep(3000);
		d.quit();
	}

}
