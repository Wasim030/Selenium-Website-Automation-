package Select_class_method;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Select_class {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
        
        driver.findElement(By.name("q")).sendKeys("mobile",Keys.ENTER);
        Thread.sleep(2000);
        
        
       WebElement element = driver.findElement(By.xpath("(//select[@class='Gn+jFg'])[1]"));
       
       Select sel = new Select(element);
       sel.selectByIndex(1);
       Thread.sleep(2000);
       sel.selectByValue("15000");
       Thread.sleep(2000);
       sel.selectByVisibleText("₹20000");
       Thread.sleep(2000);
       driver.close();
       
		
	}

}

/*                                            Select Class
 * ---------------------------------------------------------------------------------
 * select class is provide by selenium
 * it is used to handle the dropdown developed
 * by using select tag in html 
 *                                           dropdown
 *------------------------------------------------------------------------------------
 *dropdown is a webelement present in the web page
 *if we will click on the dropdown button multiple options will be visible    
 *dropdown are classified into two types 
 *    1.single select dropdown
 *    2.multi select dropdown    
 *                                      Single select dropdown
 * ------------------------------------------------------------------------------------------
 * The dropdown which user can select only one option at a time 
 * for ex
 * ------
 * Date of birth citizenship and country code dropdown 
 * 
 *                                      multi selct dropdown 
 *-----------------------------------------------------------------------------------------
 *The dropdown in which user can select more than one option at a time 
 *for ex
 *--------
 *skils	dropdown (or) prefered location dropdown     
 *                                    
 *                                  select class
 *                                      |
 *                                  handle dropdown
 *                                      |
 *                                  <select tag>
 *                                   |       |
 *                               click       sendkeys
 *                               
 *                    < select id ="country"
 *                       <option value ="india">india </option>
 *                        <option value ="pakistan">pakistan</option>
 *                         <option value ="japan">japan</option>
 *                          <option value ="Russia">Russia </option>
 *                          ..
 *                          ..
 *                          ..
 *                          ..
 *                          </select>
 *                          
 *                           Method of select class
 *-------------------------------------------------------------------------
 * select method
 *--------------
 *  1.selectByIndex(int)
 *  2.selectByValue(string)
 *  3.selectByVisibletext(string fulltext)
 *  4.selectByconstaingVisibletext(String partialtext)
 *  
 * Deselection method
 *--------------------
 *   1.DeselectByIndex(int)
 *  2.DeselectByValue(string)
 *  3.DeselectByVisibletext(string fulltext)
 *  4.DeselectByconstaingVisibletext(String partialtext)        
 *  5.DeselectAll()
 *                    Note
 *  --------------------------------------------------------
 *  return type of all above method is void 
 *  
 * operational method
 *--------------------
 *  1.get Option()              ----> List<webelement>
 *  2.getAllselected Options()  ----> List<webelement>
 *  3.getFirst select OPtions() ----> webelement is
 *  4.get wrapped Element()     ----> webelement is
 *  5.is Multiple              -----> Boolean
 *  
 * get Option()              ----> List<webelement>
 * ----------------------------------------------------------
 * this method is used to fetch all the options present in the dropdown
 * it is retrun type is list of webelement
 * 
 * getAllselected Options()  ----> List<webelement>
 * ----------------------------------------------------------------
 * this method is used to fetch all the selected options from the dropdown
 * it is return type is list<webelement>
 * 
 * getFirst select OPtions() ----> webelement is
 * ----------------------------------------------------
 * This method is used to fetch the first option whcih is selected in the dropdown from the top
 * it is return type is webelement interface
 * 
 * get wrapped Element()     ----> webelement is
 * --------------------------------------------------
 * this method is used to fetch the all the as one webelement 
 * it is return type is webelement interface
 * 
 * is Multiple              -----> Boolean
 * -----------------------------------------------
 * this method is used to check weather the dropdown is single or multiple select 
 * it is the dropdown is multi select it will return is true or false 
 * it is return type is boolean                                    
 *                                                                                    
 *                                      Steps to handle the dropdown
 * ------------------------------------------------------------------------------------------------------------------------
 * 1.Find the dropdown as webElement
 *                          WebElement element = driver.findElement(By.xpath("(//select[@class='Gn+jFg'])[1]"));
 *                          
 * 2.Create an Object of select class by passing the dropdown in constructor   
 *                           Select sel = new Select(element); 
 * 
 * 3.call the method and perform the action      
 *                            sel.selectByIndex(1);          // it will select (2000);
 *                            
 *                            
 *                            Note
 *------------------------------------------------------------------
 * * Deselection method will only work for multi select dropdown 
 * * if we will try to deslect an option of single select dropdown then will get unsupported operation exception
 * * In single select dropdown if we want to deselect any option then we have to select another option 
 *                                    
 * 
 */
