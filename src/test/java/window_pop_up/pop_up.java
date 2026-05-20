package window_pop_up;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class pop_up {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
		 ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.flipkart.com/");
	        
	        driver.findElement(By.name("q")).sendKeys("mobile",Keys.ENTER);
	        driver.findElement(By.xpath("(//a[@class='CGtC98'])[1]")).click();
	        
	        String pwid = driver.getWindowHandle();
	        
	        Set<String> allwindowid = driver.getWindowHandles();
	        
	        allwindowid.remove(pwid);
	        
	        System.out.println(driver.getTitle());
	        
	        for (String cid : allwindowid) {
	        	
	        	if (!(pwid.equals(allwindowid))){ //ignore the parent window id and it will fetch the child window 
	        		
	        		driver.switchTo().window(cid);
	        		System.out.println(driver.getTitle());
	        		
					
				}  // or this method also used to ignore the window id 
	        	
	        	
				 
				
			}
	        
	        driver.switchTo().window(pwid);
	        System.out.println(driver.getTitle());
	        driver.close();
	}
}


/*                        pop up pratice for myself 
 * -------------------------- ---------------------------------------
 * whenever we want switch from one window to another window ,we use (window id) 
 * window id also called as getwindowhandle 
 * The return type of getwindowhandle is <string>
 * The retrun type of getwindowhandles is set<string>
 * 
 *                    set interface
 *-------------------------------------------------------
 *  it is a collection order present in the java
 *  it is used to store multiple data of homogeous or hetegeous data 
 *  
 *  characteristic 
 *  -------------
 *  no duplicated 
 *  no unorder insertion 
 * 
 * -------------------------------------------------------------------------
 * 
 * 
 *               pop up 
 * ---------------------------------------------------------  
 * whenever we will perform any action on the website on a new tab or window will open that is called as window popup
 * To perform action on that newly open tab or window are have switch the driver control from one tabs to another tabs 
 * by default the driver control will be present in the first tab that is parent tab
 * newly open tab will be called as child tab 
 * every tab parent in the browser will have one window id(alphanumeric value)
 * 
 *             
 *    we can fetch the unique id by using two method 
 *    * getwindowhandle
 *    * getwindowhandles  
 *    
 *                    getwindowhandle
 *---------------------------------------------------------------------  
 * it is one of the method present in the web driver interface 
 * it is used to fetch the unique window id of parent window 
 * it a no argument method whose return type is string 
 * 
 *                    getwindowhandles
 * ---------------------------------------------------------------
 * it is one the method present in the web driver interface  
 * it is used to fetch the unique window id of all the window present in the browser 
 * it is an no argument method whose return type is set(interface)---->string 
 * As set is a unorder collection so it will not maintained the insertion but the first id which it will retrun that will of parent window
 *   
 *  i.e
 *  -----------------
 *    (set)
 *     -----------------
 *    |id1_| id3__|_id2_|
 *      |
 *      -->In selenium parent id always comes first and then unorder collection will come next that means child window tab
 *    
 *                    switchTO driver method 
 *----------------------------------------------------------
 * it is one of the method present in web driver interface 
 * it is used to switch the driver control from one to another place that place can be another window or alter or frame 
 * 
 *                    switch taglocator(interface)
 *----------------------------------------------------------------
 *              * window(string window Id)
 *              * alter()
 *              * frame()
 *              
 *              
 *               step to handle mutilpe handle or window pop up
 *-------------------------------------------------------------------------------------
 *
 *   * clicing on 1st
 *   driver.findelement(by.xpath("//div[@class='abc'][1]")).click
 *   
 *   *fetch parent window Id
 *   String parentwinId = driver.getwindowHandle();
 *   
 *   *fetch all window id's
 *   set<string>allwinId's = driverwindowHandle();
 *   
 *   *remove parent window Id from all window Id
 *   allwinIds.remove(parentwinId);
 *   
 *   for(string :windowId:allwinIds) //1st id(child)
 *   {
 *   driver.switchTo().window(window.Id);        //switch to child window
 *   system.out.println(driver.gettile());       //fetch title of child window
 *   driver.close();                             //close the window
 *   
 *   *switch back the driver control to parent window
 *    driver.switchTo().window(pwid);
	  System.out.println(driver.getTitle());   // parent title
 *    
 */