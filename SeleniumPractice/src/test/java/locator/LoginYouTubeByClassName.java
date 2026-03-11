package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginYouTubeByClassName {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("file:///C:/Users/Admin/OneDrive/Desktop/weblimk.html");
		driver.findElement(By.tagName("a")).click();
		Thread.sleep(5000);
		driver.quit();	}

}
