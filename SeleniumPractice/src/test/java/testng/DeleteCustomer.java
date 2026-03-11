package testng;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class DeleteCustomer {
	@Test(priority = 2)
	public void  create() {
			Reporter.log("data ",true);
		}
		@Test(invocationCount = 8,priority = 1)
		public void add() {
			Reporter.log("add",true);
		}
		@Test(priority = 4)
		public void died() {
			Assert.fail();
			Reporter.log("died",true);
		}@Test(priority = 3)
		public void delete() {
			Reporter.log("delecte",true);
		}
}
