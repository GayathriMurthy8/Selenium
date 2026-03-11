package mouseaction;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scroll {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d= new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.bbc.com/news");
		JavascriptExecutor j=(JavascriptExecutor) d;
		j.executeScript("window.scrollBy(0,4000)");
		Thread.sleep(4000);
		d.quit();
		
	}

}
