package Assertion;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertMethod {
	@Test
	public void title() {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://www.facebook.com/");
		String actualtitle = d.getTitle();
		String expectedtitle="facebook";
		SoftAssert s=new SoftAssert(); 
		s.assertEquals(actualtitle, expectedtitle);
		d.quit();
		s.assertAll();
	}

}
