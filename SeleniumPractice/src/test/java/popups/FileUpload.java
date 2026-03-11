package popups;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FileUpload {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait=new WebDriverWait(d,Duration.ofSeconds(5));
		d.get("https://demoapps.qspiders.com/ui?scenario=1");
		d.findElement(By.xpath("//section[text()='Popups']")).click();
		d.findElement(By.xpath("//section[text()='File Uploads']")).click();
		File f=new File("./src/test/resources/testdata/Aptitude.pdf");
		String path = f.getAbsolutePath();
//		wait.until(ExpectedConditions.titleContains("DemoApps"));
		d.findElement(By.id("resume")).sendKeys(path);
//		Thread.sleep(4000);
		d.quit();
	}

}
