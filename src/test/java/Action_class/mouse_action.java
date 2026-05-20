package Action_class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouse_action {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
        
        try {
            WebElement closePopup = driver.findElement(By.xpath("//button[contains(text(),'✕')]"));
            closePopup.click();
        } catch (Exception e) {
            System.out.println("Popup not displayed");
        }
        
        
        WebElement searchTF = driver.findElement(By.name("q"));
        
        // Locate search button
        WebElement searchButton = driver.findElement(By.xpath("//button[@type='submit']"));
 
        Actions action = new Actions(driver);
        action.sendKeys(searchTF,"laptop").perform();
        action.click(searchButton).build().perform();
        
        
        


	}

}
/*                                                       Action class
 * -------------------------------------------------------------------------------------------------------
 * it is one of the API class present in the selenium 
 * it is used to perform the mouse action
 * The method of action class or non-static methods
 * with the help of action class we can perform following action 
 * 
 *  1.click                   - click(),click(webelement) -------------------------------------->method overloadng(same name ,same method)
 *  2.Right click             - contextdick(),contextdick(webelement)--------------------------->
 *  3.double click            - doubleclick(),double lick(webelement)
 *  4.click & hold            - click and hold,click and hold(webelement)
 *  5.Drag & drop             - drag and drop(webekmenet Ele1 , webekmenet Ele2)
 *  6.release                 - release ,release(webelement)
 *  7.scroll                  - scroll To element(webelement)
 *  8.Enter data              - sendkeys(webelement,string data)
 *  9.mouse hover             -
 *  
 *                                            Steps to perform mouse action 
 *---------------------------------------------------------------------------------------------------
 * 1.Create an object of action class by passing the driver in constructor 
 *                               Actions action = new Actions(driver);
 * 2. call the method and perform the action class 
 *                                 action.sendKeys(searchTF,"laptop").perform();
        action.click(searchButton).build().perform();
        
 *                                                Build method() 
 *-------------------------------------------------------------------------------------------------------
 *it is one of the method present in action class which is used to compile the particular action
 *
 *                                               Perform method()
 *-----------------------------------------------------------------------------------------------------
 * it is a compalosry method present in action classs
 * After calling any of the method of action class we should call the perform method
 * it will only run or execute the particular action 
 *                                              
 *                                               Right Click()
 *  ---------------------------------------------------------------------------------------------
 *  Actions action =new Actions(drive);
 *  action.contextdick().perform();    // Right click on top left corner 
 *  
 *                                              Double click()
 * ---------------------------------------------------------------------------------------------- 
 * Actions action = new Actions(driver);
 * webElement word = driver.findElement(by.xapth("//strog[text()='newsLetter']);
 * action.doubleclick(word).perform();
 * Thread.sleep(2000);
 * webElement sentence = driver.findElement(by.xpath("//span[text()='word']);
 * action.doubleclick(sentence).click().perform();
 * 
 *                                               Mouse action()
 *------------------------------------------------------------------------------------------------
 * webElement sentence = driver.findElement(by.xpath("//span[text()='fashion']);
 * Actions action =new Actions(drive);
 * action.mouseToElement(elemnet).perform();
 *                                                      
 *                                              Scroll operation()
 * ---------------------------------------------------------------------------------------------------------
 * webElement sentence = driver.findElement(by.xpath("//span[text()='Kolkata Restaurant']);
 * Actions action =new Actions(drive);
 * actiom.scrollElement(element).perfrom();
 * action.click(element).perform();
 *        
 *                                              Drag and drop()
 * ----------------------------------------------------------------------b------------------------------
 * webElement sentence = driver.findElement(by.xpath("//span[text()='Mobile Charger']);
 * webElement sentence = driver.findElement(by.xpath("//div[@class='drag_column min_h_']);
 * Actions action =new Actions(drive);
 * action.dragAnddrop(drag,drop).perfrom();
 *                                              
 *                                              Click and hold release()
 * ---------------------------------------------------------------------------------------------------
 * webelement drag = driver.findelement(by.xpath("//div[text()='Mobile charger']);
 * webElement sentence = driver.findElement(by.xpath("//div[@class='drag-column- min-h']);
 * Actions action = new Actions(driver);
 * action.clickAndHold(drag).perform();
 * action,release(drop).perform();
 * 
 *  
 */
