package web;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetTitle {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	Thread.sleep(3000);
	driver.get("https://www.facebook.com/");
	Thread.sleep(3000);
	String title=driver.getTitle();
	System.out.println("Page Title is:"+title);
	Thread.sleep(2000);
	driver.quit() ;
}
}
