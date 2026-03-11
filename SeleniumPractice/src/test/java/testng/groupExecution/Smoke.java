package testng.groupExecution;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Smoke {
	@Test(priority = 2,groups="smoke") 
	public void  create() {
			Reporter.log("data ",true);
		}
		@Test(invocationCount = 8,priority = 1,groups="smoke")
		public void add() {
			Reporter.log("add",true);
		} 
		public void died() {
			Assert.fail();
			Reporter.log("died",true);
		}@Test(priority = 3,groups= {"smoke","functionality"})
		public void delete() {
			Reporter.log("delecte",true);
		}
}
