package dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class IsMultiple {
	public static void main(String[] args) throws InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.get("https://demoqa.com/select-menu");
		Thread.sleep(3000);
		WebElement address = d.findElement(By.id("oldSelectMenu"));
		Select s=new Select(address);
		boolean output = s.isMultiple();
		if(output==true) {
			System.out.println("Dropdown is multiple");
		}
		else {
			System.out.println("Dropdown is single");
		}
		d.quit();
	}


}
