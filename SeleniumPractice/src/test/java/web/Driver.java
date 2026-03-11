
package web;

import org.openqa.selenium.chrome.ChromeDriver;

public class Driver {
   public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	Thread.sleep(5000);
	driver.close();
}
}
