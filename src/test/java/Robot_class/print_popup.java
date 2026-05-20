package Robot_class;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.chrome.ChromeDriver;

public class print_popup {

	public static void main(String[] args) throws AWTException, InterruptedException {
		

		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
        
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_P);
        Thread.sleep(200);
         
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyRelease(KeyEvent.VK_P);
        Thread.sleep(200);
        
        
        robot.keyPress(KeyEvent.VK_TAB);
        robot.keyRelease(KeyEvent.VK_ENTER);
        
        
        
       
	}

}

/*Robot class
* -------------------------------------------------------------------------------------------------------
* Robot keys is used to perfrom the action of any key of keyboard
* it is provide by java and present in java.awt package
* if we not import the package it will throw the error of throws AWT Exception
* ------------------------------------------------------------------------------
* it is provide by java and present in java.awt package
* it is used to perform the keyboard action 
* it has two non static method 
*   1.keyPress
*   2.keyRelease 
*   
* Both methods will accpet key event class which constist of all the keyboard keys as Final static varaible (Constant) and the keyword is virtual keyword
* 
*/
