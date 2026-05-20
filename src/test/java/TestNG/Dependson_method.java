package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Dependson_method {
		
		@Test(dependsOnMethods = "registerTest")
		
		public void LoginTest() {
			
			Reporter.log("Login test case is pass", true);
		}
		@Test()
		
		public void registerTest() {
			
			Reporter.log("Register test case is pass",true);
		}
		@Test(dependsOnMethods = {"registerTest","LoginTest"})
		
		public void purchase() {
			Reporter.log("purchase teest case is pass",true);
		}
		
	}

/*                      @Test(dependsonMethods= String[])
 * ------------------------------------------------------------------------------------
 * This attribute is used to stablize the dependency between the testcase present inside the same class
 * It testclass canbe dependent on another testcase or more than one testcase 
 * 
 */
