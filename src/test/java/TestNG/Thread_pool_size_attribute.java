package TestNG;

public class Thread_pool_size_attribute {
	
	
	
	

}

/*                             ThreadpoolSize=int
 * -------------------------------------------------------------------
 * Syntax
 * --------
 * this attribute is used to set the execution duration of particular test case
 * if the test case getting the execute in given duration then test case will get pass otherwise test case will get fail
 *  
 *                           Thread pool size attribute
 *                           --------------------------
 * This attribute is used to open multiple window of browser of an simultanously
 * it will accpet (int) type data and default value 1
 *                       
 *                                   syntax
 *                                   ------
 *                       --------------------------------------------
 *                       |@Test(invocationCount=5, threadPoolsize=2)|
 *                        ------------------------------------------
 *  By using this two attribute together we can achieve at type of parallel execution where one script will get execute in multiple window of an browser simultanously 
 *  
 */
