package dropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetOption {
public static void main(String[] args) throws InterruptedException {
	WebDriver d=new ChromeDriver();
	d.manage().window().maximize();
	d.get("https://demoapps.qspiders.com/ui?scenario=1"); 
	Thread.sleep(5000);
	d.findElement(By.xpath("//section[text()='Dropdown']")).click();
	Thread.sleep(4000);
	d.findElement(By.xpath("//a[text()='Multi Select']")).click();
	Thread.sleep(4000);
	WebElement address = d.findElement(By.id("select-multiple-native"));
	Select s= new Select(address);
	List<WebElement> alloption = s.getOptions();
	int count = alloption.size();
	
	for(int i=0;i<count;i++) {
		String option=alloption.get(i).getText();
		System.out.println(option);
	}
	Thread.sleep(4000);
	d.quit();
}
}
