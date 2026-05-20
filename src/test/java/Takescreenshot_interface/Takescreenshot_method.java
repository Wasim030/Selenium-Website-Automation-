package Takescreenshot_interface;


import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Takescreenshot_method {
	
	 public static void main(String[] args) throws IOException {
		 System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe"); 
	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	    
	        driver.get("https://demowebshop.tricentis.com/electronics");
	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File source = ts.getScreenshotAs(OutputType.FILE);
	        File destination = new File("./src/test/resources/screenshots/facebook.png");
	        FileHandler.copy(source, destination); 
		
	}

}


/*                      Takescreenshot
 * --------------------------------------------------------------------
 * It is one of the interface present in selenium (functional interface)
 * it is use to take the screenshot of failed testcase
 * we can take the screenshot & webpage as well as webelement
 * it has one non static abstract method 
 * 
 *                           i.e
 * ---------------------------------------------------
 * file---> getscreenshotAs(output type-file)
 * string----> BASE64
 * byte[]----->BYTES
 * 
 *                     output type interface
 *---------------------------------------------------------------
 *it is one of the interface present in selenium which is consist of three static final varaible (constant)
 *          *FILE 
 *          *BYTE64
 *          *BYTE[]
 *          
 *          SC(interface) typecasting
 *             |  
 *             WD
 *             |
 *            RWD          takescrenshot(interface)
 *             |
 *upcasting   CD            downcasting
 *          
 *          
 *      steps to takescreenshot of webpage
 *-------------------------------------------------------------------------   
 * 1.typecaste the driver into takescrenshot interface
 * ( TakesScreenshot ts = (TakesScreenshot) driver;)
 * 
 * 2.call the method to take screenshot
 *  (File source = ts.getScreenshotAs(OutputType.FILE);)
 *  
 * 3.creating a file in main memory
 *(File destination = new File("./src/test/resources/screenshots/facebook.png");)
 * 
 * 4.copy the screenshot from RAm to main memory
 * (FileHandler.copy(source, destination); )
 *    
 */

