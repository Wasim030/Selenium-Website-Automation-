package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enable_TestNG {
	
	@Test()
	
	public void LoginTest()
	{
		Reporter.log("Login test case is pass", true);
	}
	@Test(enabled = true)
	public void registerTest() {
		Reporter.log("Register test case is pass",true);
	}
	@Test
	
	public void purchase() {
		
		Reporter.log("purchase test case is pass",true);
	}

}
/*                    @Test(enabled = true)
 * ---------------------------------------------------
 * This attribute is used to disable a particular testcase 
 * we can disable the testcase by given enable =false
 * 
 */
