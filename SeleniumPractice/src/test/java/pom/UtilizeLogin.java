package pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class UtilizeLogin {
	@Test
	public void fetchTextField() {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://www.facebook.com");
		LoginPage lp=new LoginPage(d);
		WebElement textfield = lp.getUntbx();
		d.navigate().refresh();
		textfield.sendKeys("abc@gmail");
		d.navigate().refresh();
		lp.getPwtb().sendKeys("12345");
		d.navigate().refresh();
		lp.getLgbtn().click();
		d.quit();
	}

}
