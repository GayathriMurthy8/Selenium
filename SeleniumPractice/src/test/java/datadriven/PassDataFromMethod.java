package datadriven;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import datadriven.Methods.Propertyfile;

public class PassDataFromMethod {
public static void main(String[] args) throws IOException {
	WebDriver d=new ChromeDriver();
	d.manage().window().maximize();
	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	Propertyfile m=new Propertyfile();
	String url = m.readData("url");
	d.get(url);
	String un = m.readData("username");
	d.findElement(By.id("username")).sendKeys(un);
	String pwd=m.readData("password");
	d.findElement(By.name("pwd")).sendKeys(pwd);
	d.findElement(By.xpath("//div[text()='Login ']")).click();
	d.quit();
}
}
