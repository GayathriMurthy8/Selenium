package Assertion;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class VerifyTitle {
@Test
public void title() {
WebDriver d=new ChromeDriver();
d.manage().window().maximize();
d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
d.get("https://www.facebook.com/");
String actualtitle = d.getTitle();
String expectedtitle="facebook";
if (actualtitle.equals(expectedtitle)) 
	Reporter.log("Title is matching",true);
	
else 
	Reporter.log("Title is not matching",true);
d.quit();

}
}
