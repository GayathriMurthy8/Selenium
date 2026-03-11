package TakesScreenShot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.google.common.io.Files;

public class CaptureScreenShot {
	@Test
	public void captureScreenShots() throws IOException, InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://www.facebook.com/");
		TakesScreenshot t=(TakesScreenshot)d;
		File scr = t.getScreenshotAs(OutputType.FILE);
		File des=new File("./StoreScreenShots/ss.png");
		Files.copy(scr, des);
		Thread.sleep(5000);
		d.quit();
		
	}

}
