package testng.annotation;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.google.common.io.Files;

public class ListernerImplementation extends BaseClass implements ITestListener{

	
	
	
	@Override
	public void onTestStart(ITestResult result) {
	Reporter.log("TestScrpit Executing Started By complier",true);	
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("TestScrpit Executed Successfully",true);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getName();
		MethodsDate m=new MethodsDate();
		String dateandtime = m.dateAndTime();
		TakesScreenshot t=(TakesScreenshot)d;
		File scr = t.getScreenshotAs(OutputType.FILE);
		File des=new File("./StoreScreenShots/"+ name+dateandtime +".png");
		try {
			Files.copy(scr, des);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Reporter.log("TestScrpit Execution Failed",true);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
	Reporter.log("Execution Starts Now",true);
	}

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("Execution ends Now",true);
	}
	

}
