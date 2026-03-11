package web;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetCurrentUrl {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/ ");
		String url=driver.getCurrentUrl();
		System.out.println(url);
		Thread.sleep(3000);
		driver.quit();
		
	}

}
