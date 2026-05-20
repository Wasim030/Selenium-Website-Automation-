package generic_class;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners_implementation implements ITestListener {

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		
		TakesScreenshot ts = (TakesScreenshot) LearningListeners.driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./src/resources/screenshots/"+result.getName()+".png");
		FileHandler.copy(src, dest); //try and catch block 
	}
	
	
	

}
