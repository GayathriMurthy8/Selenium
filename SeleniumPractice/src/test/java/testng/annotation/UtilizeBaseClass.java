package testng.annotation;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(ListernerImplementation.class)
public class UtilizeBaseClass extends BaseClass {
	@Test
	public void ClickOnTask() {
		d.findElement(By.xpath("//span[text()='Tasks']")).click();
		Reporter.log("opened Task",true);
	}
	@Test
	public void ClickOnReports() {
		d.findElement(By.xpath("//span[text)='Reports']")).click();
		Reporter.log("opened Reports",true);
	}
	@Test
	public void ClickOnUsers() {
		d.findElement(By.xpath("//span[text()='Users']")).click();
		Reporter.log("opened Users",true);
	}

}
