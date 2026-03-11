package testng.annotation;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import datadriven.Methods.Propertyfile;

public class BaseClass {
  public static WebDriver d;
  public Propertyfile p;
@BeforeSuite
public void dataBaseConncetion() {
	Reporter.log("DataBase connceted successfully",true);
}
@BeforeTest
public void launchBroswer() throws IOException {
	 d=new ChromeDriver();
	 d.manage().window().maximize();
	 d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	 p=new Propertyfile();
	 String url = p.readData("url");
	 d.get(url);
	 Reporter.log("launchBrowser successfully",true);
}
@BeforeMethod
public void login() throws IOException {
	String un = p.readData("username");
	d.findElement(By.id("username")).sendKeys(un);
	String pwd=p.readData("password");
	d.findElement(By.name("pwd")).sendKeys(pwd);
	d.findElement(By.xpath("//div[text()='Login ']")).click();
	Reporter.log("login successfully",true);
}
@AfterMethod
public void logout() {
	d.findElement(By.xpath("//div[@class='pages-navigation-Popups-ProfilePopup-userProfileButton--A8YEuKGx']")).click();
	d.findElement(By.xpath("//div[text()='Logout']")).click();
	Reporter.log("logout successfully",true);
}
@AfterTest
public void closeBrowser() {
	d.quit();
	Reporter.log("Browser closed successfully",true);
}
@AfterSuite
public void closeDB() {
	Reporter.log("closedDataBase",true);
}
}
