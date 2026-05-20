package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestNG_priority_ {
	
	@Test(priority = 1)
	public void loginTest() {
		Reporter.log("login test case is pass.........", true);
	}
	@Test(priority = -1)
	public void RegisterTest() {
		Reporter.log("Register test is pass...........", true);
	}
	@Test(priority = 2)
	public void purchaseTest() {
		Reporter.log("purchase test is pass......", true);
	}

}

/*             @Test(priority = int)
 * ------------------------------------------------------
 * It is used to execute the muliple @test of same class in defined order 
 * 
 *            helper Attributes @test
 * ----------------------------------------------
 *  To execute N number of attribute @test in user define order
 *  
 *  1. @Test(priority=int)
 *   --------------------
 *   
 *   Ex
 *   ---(-)infinity--->0------->(+)infinity----------> lowest priority
 *           |         |
 *           |         |---> default priority
 *           highest
 *           priority
 * 
 *    methods of downloading the TestNg framework
 * ----------------------------------------------------------------------
 * firt we go to help section in the eclipise
 * after that, in help section we have to click the eclipise markup place 
 * when we click the eclipise markup place after that iw will show the search button option in that we have to search the testNG
 * and then click the install button it will automatically installed and download the packages 
 * while downloading the packages some suggestion will be appear on the screen in that we select the allselect and ok
 * after succesfully downloaded the TestNg 
 * next step is download the dependency 
 * in that we have open the browser and that search the Mv repository 
 * after downloading the laest version of the testNg depency download after that succesfully download we have to copy the dependency past on the pomxml fie in the eclipise 
 * 
 * 
 */
