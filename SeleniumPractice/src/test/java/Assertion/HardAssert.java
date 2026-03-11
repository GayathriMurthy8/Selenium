package Assertion;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert {
	@Test
	public void title() {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://www.facebook.com/");
		String actualtitle = d.getTitle();
		String expectedtitle="facebook";
		Assert.assertEquals(actualtitle, expectedtitle);//we have problem it stop at fail stm and it not go for next stm
		d.quit();
	}

}
