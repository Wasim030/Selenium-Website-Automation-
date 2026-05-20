package iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class iframe_driver {

    public static void main(String[] args) throws InterruptedException {
        
        System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver.exe");
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.zomato.com/india");
  
        driver.findElement(By.linkText("Log in")).click();
    
        WebElement iframeElement = driver.findElement(By.id("auth-login-ui"));
        driver.switchTo().frame(iframeElement);
        Thread.sleep(2000);
        
        driver.findElement(By.xpath("//input[@type='number']")).sendKeys("123456789");
        

        driver.findElement(By.xpath("//*[name()='svg' and @class='sc-rbbb40-0 fJjczH']")).click();
        

        driver.switchTo().defaultContent();
        

        driver.findElement(By.linkText("Sign up")).click();
        
        Thread.sleep(2000); 
        driver.quit();
    }
}


/*                                       iframe
* --------------------------------------------------------------------------------------------
*  iframe stands for Inline frame
*  it is one of the tag present in the html ,which is used to merge or combine or embed more than one html document
*  developer will use iframe tag ,when the want to display the adventerizement in the website or when multiple developer woring on the same webpage then they will merge webpage by using iframe tag
*  
*                             why using iframe tag 
*  ---------------------------------------------------------------------
*  1.for advertisement the product of other company 
*  2.complex webpage that means too much element present in the webpage to use the iframe for merging the two or more website 
*  because of one develpor doesnt developed complete website so that ,
*  it will happen but require more time to complete the single person so that we go for iframe method ,
*  In this method multipe developer work in the mutiple webpage after that merge or combine them into single webpage  
*        
*  hierachy of ifame types
*  -------------------------------
*                 iframe
*                   |
*                 inline frame
*                   |
*                 merge the more than one document
*                 
*                 types of iframe
*---------------------------------------------------
*                 
* webpage -------->Single iframe
* iframe
*                 
* wepage---------->multi iframe
* iframe1 
* iframe2
* 
* wepage----------> Nested iframe
* iframe1
* iframe2
* iframe3
* 
*                                        if occur the Exception 
* -------------------------------------------------------------------------------------------------
* if any webelement is present inside the iframe tag then to perform any action on such webelement it will throw the NoSuchElement Exception then we have to swtich the driver control to the iframe by using (switch To methods)---->it return type is tragetlocator(interface)
* 
*                   
*                        
*                        hierachy of switchTo()------------------->it return type is Trgetlocator(interface)
* ---------------------------------------------------------------------------------------------------------
*                 SwitchTo()------------------>targetLoactor(interface)
*                                                 |
*                                                 |-----------> window(string id) 
*                                                 |-----------> alter()
*                                                 |-----------> frame(int index)
*                                                 |-----------> frame(string id/name)
*                                                 |-----------> frame(webElement frameElement)
*                                                 |-----------> parentframe()
*                                                 |-----------> default content()
*                                                 
*                                   it is the reason for NoSuchElement Exception occur
*  ------------------------------------------------------------------------------------------------------------  
*              1.webElement not at all present
*              2.locators is wrong
*              3.Synuchroization
*              4.WebElement present in the new tab/window
*              5.webElement present in iframe tag 
*              
*              methods 
*                                               
*                                     frame method()
* ------------------------------------------------------------------------------------------
* This method is used to switch the driver control from main page to any frame
* it is a overloaded method ,which will accpet int,string or webElement as an argument
* 
*                                    default content()
* ------------------------------------------------------------------------------------------
* This method is used to switch back the driver control from any iframe to the main page
* 
*                                    parent frame()
* -----------------------------------------------------------------------------------------
* This method is used to switch the driver control from child frame to any parent frame
* 
* 
* 
* 
*/
