package TestNG;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestNG_Listeners implements ITestListener {
	
	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		
		//typecast the driver for takesceenshot
		
		
	}

}



/*                                          Listeners    
 * -----------------------------------------------------------------------------------------------------
 * 
 * 
*/
