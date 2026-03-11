package popups;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenPopup {
	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.get("https://renew.careinsurance.com/");
		d.findElement(By.id("dob")).click();
		d.findElement(By.xpath("//span[text()='2026']")).click();
	}

}
