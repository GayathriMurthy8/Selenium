package datadriven;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//import datadriven.Methods.Excel;
//import datadriven.Methods.MethodData;
import datadriven.Methods.Methods;

public class AssignmentActitime {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver d=new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Methods m= new Methods();
		String url = m.readData("url");
		d.get(url);
		String un = m.readData("username");
		d.findElement(By.id("username")).sendKeys(un);
		String pwd=m.readData("password");
		d.findElement(By.name("pwd")).sendKeys(pwd);
		d.findElement(By.xpath("//div[text()='Login ']")).click();
		d.findElement(By.xpath("//span[text()='Tasks']")).click();
		d.findElement(By.xpath("//div[@class='addNewButton']")).click();
		d.findElement(By.xpath("//div[text()='New Customer']")).click();
//		Excel e=new Excel();
		String name = m.ReadFromExcelStringData("CustomerData", 1, 1);
		d.findElement(By.xpath("//input[@class='inputFieldWithPlaceholder newNameField inputNameField']")).sendKeys(name);
		String des = m.ReadFromExcelStringData("CustomerData", 1, 2);
		d.findElement(By.xpath("//textarea[@placeholder='Enter Customer Description']")).sendKeys(des);
		d.findElement(By.xpath("//div[@class='commitButtonPlaceHolder']/following-sibling::div")).click();
		Thread.sleep(3000);
		Alert a = d.switchTo().alert();
		a.accept();
		Thread.sleep(3000);
		d.quit();
		
	}

}
