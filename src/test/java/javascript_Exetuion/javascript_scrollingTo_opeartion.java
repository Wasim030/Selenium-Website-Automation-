package javascript_Exetuion;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class javascript_scrollingTo_opeartion {

	public static void main(String[] args) throws InterruptedException {
		
		 System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe"); 
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demowebshop.tricentis.com/electronics");
	        
	      JavascriptExecutor js =  (JavascriptExecutor) driver; 
	      Thread.sleep(2000);
	      js.executeScript("window.scrollTo(0,200)");
	      Thread.sleep(2000);
	      js.executeScript("window.scrollTo(0,200)");	      
		
		

	}

}

/*                              javascript executor(interface)
 *---------------------------------------------------------------------------------------------                 
 * 
 * it is one of the interface present in the selenium 
 * it is used to perform javascript operation in java selenium or javascript executor interface is used to executed the javascript code in java selenium 
 * with the help of java some opeartion are not possible like 
 * 
 *      1.scrolling operation 
 *      2.handling hidden webElement
 *      3.handling disable webelement 
 *      
 * To perform this operation we will used javascript executor interface but it doesnt mean we can perfrom only three operation 
 * whatever we will do by using java selenium ,we can do by using javascript executor(interface)
 * 
 *                                                   1.Scrolling opeartion
 *------------------------------------------------------------------------------------------------------------------------------
 *
 *           hiearchy of Scrolling opeartion 
 *-----------------------------------------------------------------------------------------
 *                                                        Scrolling opeartion
 *                                                                |
 *                                                                |
 *                                      ---------------------------------------------------------
 *                                      |                                                        |
 *                                      |                                                        |
 *                                      |                                                        |
 *                                    Scroll                                                WebElement                       
 *                            Scrolling
 *  -------------------------------------------------------------------------                                                                                   
 *  In horizontal Scroll,if we are moving right direction it will be postive 
 *  In horizontal Scroll,if we are moving left direction it will be negative 
 *  In vertical scroll,if we moving right direcction it will be postive 
 *  In vertical scroll,if we moving left direcction it will be negative   
 *                                     
 *                                       methods of javascript Executor interface 
 * ------------------------------------------------------------------------------------------------------------------------------------------- 
 * This interface is having two non -static abstract method 
 *       1.executeScript(String jscode,[object obj])
 *       2.exectueAsyncScript(String jscode,[object obj])
 *                                              |
 *                                              |
 *                                   It is optional to enter the webelement 
 *                                   
 * both the method will accpet one is string type javascript code and secon one is "object" type webElement and this second argument is optional
 *                        
 *                        S.C(interface)             Typecasting
 *                        | --------------------------
 *                 ------W.D (interface) ------------javascriptExector(interface)
 *                 |      |                         |
 *       upcasting |      |-------------------------
 *                 |      RWD(class)
 *                 |      |
 *                 ------CD(class)
 *                        
 *                        ScrolBy(0,200)
 *                        ----------------
 * it will scroll the scroll bar always from the current position
 *                        scrollTO(0,200)
 *                        -------------------
 *it will scroll the scroll bar always from the initial poistion
 *                            
 *                         scroll opeartion webelment 
 * -----------------------------------------------------------------------------     
 *          arguments[0].scrollIntoView(true)
 *          -----------------------------------    
 * This javascript function is used to scroll to any webelement
 * it will accpet boolean type argument 
 * if we will pass the argument is true element will scroll and visible at top of the webpage 
 * if we will pass the argument is false element will scroll and visible at bottom of the webpage 
 * 
 * Real time example
 * -----------------
 * suppose we are testing an e-commerce website like flipkart
 * In this flipkart product listing are loaded dynamically when we scroll down
 * selenium may not load them automatically ,so we are use javascript executor to scroll untill the new product load
 *                    
 *                  How to scroll to end of the webpage
 *                  ----------------------------------
 *    javaScriptExecutor js = (javascriptExecutor) driver;
 *    js.executor("window.scrollTo(0,document.body.scrollHeight)");
 *                  
 *                 How to enter data into text fields by using Js
 *                 -----------------------------------------------
 *    webElement element=driver.findelement(by.id("custome_gender"));
 *    javaScriptExecutor js = (javascriptExecutor) driver;
 *    js.executorscript("argument[0].value='lesbian',element);
 *    
 *                how to click on any webelment bu using js
 *                ------------------------------------------
 *    webelement element=driver.findelement(by.xpath("//button[@type='submit']");
 *    javaScriptExecutor js = (javascriptExecutor) driver;
 *    js.javascript("argument[0].click()",element);
 *    
 *                way to click on button
 *                ----------------------
 *  webdriver interface
 *  ------------------        
 *            1.clcick();
 *            2.sendkeys(keys.Enter)
 *            3.submit()
 *            
 *  Action class
 *  ------------
 *            1.click(webElement)
 *  
 *  javascriptExecutor interface
 *  ------------------------------
 *             1.argument[0].click();
 *             
 *             way to enter data into the textfields
 *             -------------------------------------
 *  
 *  webelement interface
 *  -------------------
 *               1.sendkeys(string args)
 *  action class
 *  ------------
 *               1.sendkeys(webelement ele,string args)
 *               
 *  javascriptExector interface
 *  ---------------------------
 *  argument[0].value='data';
 *  
 *  
 *            
 *            
 *
 */ 
