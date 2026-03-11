package testng.groupExecution;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Functionality {
	@Test(priority = 2,groups= {"functionality","smoke"}) 
	public void  create() {
			Reporter.log("data ",true);
		}
		@Test(invocationCount = 8,priority = 1,groups="functionality")
		public void add() {
			Reporter.log("add",true);
		} 
		public void died() {
			Assert.fail();
			Reporter.log("died",true);
		}@Test(priority = 3,groups="functionality")
		public void delete() {
			Reporter.log("delecte",true);
		}
}
