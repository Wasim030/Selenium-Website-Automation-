package Syncronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Implicity_wait {

	public static void main(String[] args) {
		

		 System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe"); 
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	        
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	        
	        driver.findElement(By.name("username")).sendKeys("Admin");
	        driver.findElement(By.name("password")).sendKeys("admin123");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		

	}

}
/* what is wait 
 * can we use thread.sleep
 * multi inheritance not for class
 * 
 *                                        Syncronization
 * -----------------------------------------------------------------------------------------
 * sync means matching or runing with the same speed
 * syncronization is used to match the speed of script with the speed of application
 * when the application will be under development it perfoamnce will very slow, webelements will take time to load into the web page and our script will throw No SuchElemment Exception 
 * we can achieve syncronization three ways 
 * 
 *    1. implicity wait --------------|
 *    2.explicity wait---------- { smart wait }
 *    3.fluent wait ------------------|
 *    
 *                                           flowchar
 *  --------------------------------------------------------------------------------------------------------
 *                                  present in the note
 *                                  ===================
 *                          implicity wait
 * -----------------------------------------------------------
 * It is a one of the smart way present in the selenium
 * it will work findelement and findelements methods
 * whenever in the script findelement or findelements come ,it will check element is present or not
 * if element is present control move to the next line 
 * if element is not present then after 500ms(million second) again it will check element are is present or not 
 * This process will run untill maximum time will become '0'
 * After maximum time also if element is not present ,it will throw NosuchElement Exception 
 * 
 * 
 * syntax
 * ------
 *    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	        
	        driver.findElement(By.name("username")).sendKeys("Admin");
	        driver.findElement(By.name("password")).sendKeys("admin123");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
		
 * 
 *                          Explicit_wait
 * -------------------------------------------------------------------------------------
 * it is one of the smart wait present in the selenium
 * it will work for expected condition
 * it will not wait for complete time as soon as condition if it is statisfied control moves to the next line
 * there are total 50+ conditions present in the explicit wait
 * 
 * syntax
 * ------
 *  
 * 
 * for ex
 * -------
 *     title Is("title")
 *     urlconains("partial url")
 *     visibility of webelement located by(locator)
 *     elementTo be clickable(locator)
 *     textTO Be (locator."text")
 *     alertTopresent()
 *     
 *After that given time also if condition is not satisified then it will throw Timeout Exception
 *
 *                         flowchart
 * ------------------------------------------------------------------
 *                                  present in the note
 *                                  ===================
 *                          Fluent wait
 * ---------------------------------------------------------------------
 * it is one of the smart wait present in the selenium
 * it is exactly same as explicit wait ,it will also work for excepted condition but while using fluent wait we can change the polling point time as well as we can ignore the exception
 * 
 * 
 * 
 * 
 */
