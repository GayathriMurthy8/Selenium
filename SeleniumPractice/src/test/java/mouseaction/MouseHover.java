package mouseaction;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {
	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.get("https://www.vtiger.com/");
		WebElement address = d.findElement(By.id("companyDropdown"));
		Actions a=new Actions(d);
		a.moveToElement(address).perform();
		d.findElement(By.linkText("Contact Us")).click();
		String mob = d.findElement(By.xpath("//p[contains(text(),'+91 9243602352' )]")).getText();
		System.out.println(mob);
		d.quit();
	}

}
