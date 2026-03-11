package testng.annotation;

import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotation {
@BeforeSuite
public void conncetDataBase() {
	Reporter.log("conncet to database",true);
}
@BeforeTest
public void lunchBrowser() {
	Reporter.log("lunchBrowser",true);
}
@BeforeMethod
public void login() {
	Reporter.log("Login Successfull",true);
}
@Test
public void addCustomer() {
	Reporter.log("addcustomer",true);
}
@Test
public void createCustomer() {
	Reporter.log("createcustomer",true);
}
@AfterMethod
public void logout() {
	Reporter.log("logout addcustomer",true);
}
 

@AfterTest
public void closeBrowser() {
	Reporter.log("BrowserClose",true);
}
@AfterSuite
public void closeDataBase() {
	Reporter.log("DataBaseClosed",true);
}
}
